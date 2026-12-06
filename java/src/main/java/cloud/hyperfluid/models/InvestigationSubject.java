// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Where the selected lines come from.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = InvestigationSubject.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = InvestigationSubject.ContainerApp.class, name = "container_app"),
    @JsonSubTypes.Type(
            value = InvestigationSubject.ManagedPostgresql.class,
            name = "managed_postgresql"),
    @JsonSubTypes.Type(value = InvestigationSubject.Organization.class, name = "organization")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class InvestigationSubject {

    private InvestigationSubject() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code container_app} variant.
     *
     * @return whether it is
     */
    public final boolean isContainerApp() {
        return this instanceof ContainerApp;
    }

    /**
     * This value as the {@code container_app} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ContainerApp asContainerApp() {
        if (this instanceof ContainerApp) {
            return (ContainerApp) this;
        }
        throw new IllegalStateException("not the container_app variant: " + kind());
    }

    /**
     * Whether this is the {@code managed_postgresql} variant.
     *
     * @return whether it is
     */
    public final boolean isManagedPostgresql() {
        return this instanceof ManagedPostgresql;
    }

    /**
     * This value as the {@code managed_postgresql} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ManagedPostgresql asManagedPostgresql() {
        if (this instanceof ManagedPostgresql) {
            return (ManagedPostgresql) this;
        }
        throw new IllegalStateException("not the managed_postgresql variant: " + kind());
    }

    /**
     * Whether this is the {@code organization} variant.
     *
     * @return whether it is
     */
    public final boolean isOrganization() {
        return this instanceof Organization;
    }

    /**
     * This value as the {@code organization} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Organization asOrganization() {
        if (this instanceof Organization) {
            return (Organization) this;
        }
        throw new IllegalStateException("not the organization variant: " + kind());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + kind());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code container_app} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitContainerApp(InvestigationSubjectContainerAppVariant value);

        /**
         * Visits the {@code managed_postgresql} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitManagedPostgresql(InvestigationSubjectManagedPostgresqlVariant value);

        /**
         * Visits the {@code organization} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitOrganization(InvestigationSubjectOrganizationVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown InvestigationSubject variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code InvestigationSubject}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InvestigationSubject fromJson(String json) {
        return Utils.parse(json, InvestigationSubject.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code container_app} variant. */
    @JsonTypeName("container_app")
    public static final class ContainerApp extends InvestigationSubject {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private InvestigationSubjectContainerAppVariant data;

        private ContainerApp() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ContainerApp(InvestigationSubjectContainerAppVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ContainerApp of(InvestigationSubjectContainerAppVariant data) {
            return new ContainerApp(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "container_app";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvestigationSubjectContainerAppVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ContainerApp that = (ContainerApp) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ContainerApp{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitContainerApp(data);
        }
    }

    /** The {@code managed_postgresql} variant. */
    @JsonTypeName("managed_postgresql")
    public static final class ManagedPostgresql extends InvestigationSubject {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private InvestigationSubjectManagedPostgresqlVariant data;

        private ManagedPostgresql() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ManagedPostgresql(InvestigationSubjectManagedPostgresqlVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ManagedPostgresql of(InvestigationSubjectManagedPostgresqlVariant data) {
            return new ManagedPostgresql(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "managed_postgresql";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvestigationSubjectManagedPostgresqlVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ManagedPostgresql that = (ManagedPostgresql) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ManagedPostgresql{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitManagedPostgresql(data);
        }
    }

    /** The {@code organization} variant. */
    @JsonTypeName("organization")
    public static final class Organization extends InvestigationSubject {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private InvestigationSubjectOrganizationVariant data;

        private Organization() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Organization(InvestigationSubjectOrganizationVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Organization of(InvestigationSubjectOrganizationVariant data) {
            return new Organization(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "organization";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvestigationSubjectOrganizationVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Organization that = (Organization) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Organization{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitOrganization(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends InvestigationSubject {
        @JsonProperty("kind")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("kind")
        public String kind() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
