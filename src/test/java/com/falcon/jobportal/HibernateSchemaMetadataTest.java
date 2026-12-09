package com.falcon.jobportal;

import com.falcon.jobportal.entity.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HibernateSchemaMetadataTest {

    @Test
    void allDomainEntitiesHaveEntityTableAndIdAnnotations() {
        List<Class<?>> entities = List.of(
                User.class,
                AboutUser.class,
                ProfilePic.class,
                Resume.class,
                Education.class,
                Experience.class,
                Company.class,
                Job.class,
                AppliedJob.class,
                ContactMessage.class
        );

        for (Class<?> entityClass : entities) {
            assertNotNull(entityClass.getAnnotation(Entity.class), entityClass.getSimpleName() + " missing @Entity");
            Table table = entityClass.getAnnotation(Table.class);
            assertNotNull(table, entityClass.getSimpleName() + " missing @Table");
            assertFalse(table.name().isBlank(), entityClass.getSimpleName() + " has blank @Table name");

            boolean hasId = Arrays.stream(entityClass.getDeclaredFields())
                    .anyMatch(f -> f.isAnnotationPresent(Id.class));
            assertTrue(hasId, entityClass.getSimpleName() + " missing @Id field");
        }
    }

    @Test
    void appliedJobHasUniqueUserJobConstraint() {
        Table table = AppliedJob.class.getAnnotation(Table.class);
        assertEquals("applied_jobs", table.name());
        assertEquals(1, table.uniqueConstraints().length);
        assertArrayEquals(new String[]{"user_id", "job_id"}, table.uniqueConstraints()[0].columnNames());
    }

    @Test
    void jobEntityIncludesExtendedDetailsFields() throws NoSuchFieldException {
        List<String> expectedFields = List.of(
                "jobProfile", "company", "experience", "description",
                "salary", "noOpening", "location", "timeVenue",
                "companyEmail", "contactPersonName", "contactPersonProfile", "contactPersonPhone"
        );
        for (String name : expectedFields) {
            Field f = Job.class.getDeclaredField(name);
            assertNotNull(f);
        }
    }
}
