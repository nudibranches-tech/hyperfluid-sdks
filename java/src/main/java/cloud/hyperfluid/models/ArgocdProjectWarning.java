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
 * What the AppProject check found beyond the org's environments.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = ArgocdProjectWarning.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(
            value = ArgocdProjectWarning.DestinationOutsideEnvironments.class,
            name = "destination_outside_environments"),
    @JsonSubTypes.Type(
            value = ArgocdProjectWarning.ClusterResourcesAllowed.class,
            name = "cluster_resources_allowed"),
    @JsonSubTypes.Type(
            value = ArgocdProjectWarning.ProjectUnreadable.class,
            name = "project_unreadable")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class ArgocdProjectWarning {

    private ArgocdProjectWarning() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code destination_outside_environments} variant.
     *
     * @return whether it is
     */
    public final boolean isDestinationOutsideEnvironments() {
        return this instanceof DestinationOutsideEnvironments;
    }

    /**
     * This value as the {@code destination_outside_environments} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final DestinationOutsideEnvironments asDestinationOutsideEnvironments() {
        if (this instanceof DestinationOutsideEnvironments) {
            return (DestinationOutsideEnvironments) this;
        }
        throw new IllegalStateException(
                "not the destination_outside_environments variant: " + kind());
    }

    /**
     * Whether this is the {@code cluster_resources_allowed} variant.
     *
     * @return whether it is
     */
    public final boolean isClusterResourcesAllowed() {
        return this instanceof ClusterResourcesAllowed;
    }

    /**
     * This value as the {@code cluster_resources_allowed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ClusterResourcesAllowed asClusterResourcesAllowed() {
        if (this instanceof ClusterResourcesAllowed) {
            return (ClusterResourcesAllowed) this;
        }
        throw new IllegalStateException("not the cluster_resources_allowed variant: " + kind());
    }

    /**
     * Whether this is the {@code project_unreadable} variant.
     *
     * @return whether it is
     */
    public final boolean isProjectUnreadable() {
        return this instanceof ProjectUnreadable;
    }

    /**
     * This value as the {@code project_unreadable} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ProjectUnreadable asProjectUnreadable() {
        if (this instanceof ProjectUnreadable) {
            return (ProjectUnreadable) this;
        }
        throw new IllegalStateException("not the project_unreadable variant: " + kind());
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
         * Visits the {@code destination_outside_environments} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDestinationOutsideEnvironments(
                ArgocdProjectWarningDestinationOutsideEnvironmentsVariant value);

        /**
         * Visits the {@code cluster_resources_allowed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitClusterResourcesAllowed(ArgocdProjectWarningClusterResourcesAllowedVariant value);

        /**
         * Visits the {@code project_unreadable} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitProjectUnreadable(ArgocdProjectWarningProjectUnreadableVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown ArgocdProjectWarning variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdProjectWarning}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdProjectWarning fromJson(String json) {
        return Utils.parse(json, ArgocdProjectWarning.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code destination_outside_environments} variant. */
    @JsonTypeName("destination_outside_environments")
    public static final class DestinationOutsideEnvironments extends ArgocdProjectWarning {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ArgocdProjectWarningDestinationOutsideEnvironmentsVariant data;

        private DestinationOutsideEnvironments() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public DestinationOutsideEnvironments(
                ArgocdProjectWarningDestinationOutsideEnvironmentsVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static DestinationOutsideEnvironments of(
                ArgocdProjectWarningDestinationOutsideEnvironmentsVariant data) {
            return new DestinationOutsideEnvironments(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "destination_outside_environments";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ArgocdProjectWarningDestinationOutsideEnvironmentsVariant data() {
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
            DestinationOutsideEnvironments that = (DestinationOutsideEnvironments) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "DestinationOutsideEnvironments{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDestinationOutsideEnvironments(data);
        }
    }

    /** The {@code cluster_resources_allowed} variant. */
    @JsonTypeName("cluster_resources_allowed")
    public static final class ClusterResourcesAllowed extends ArgocdProjectWarning {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ArgocdProjectWarningClusterResourcesAllowedVariant data;

        private ClusterResourcesAllowed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ClusterResourcesAllowed(ArgocdProjectWarningClusterResourcesAllowedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ClusterResourcesAllowed of(
                ArgocdProjectWarningClusterResourcesAllowedVariant data) {
            return new ClusterResourcesAllowed(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "cluster_resources_allowed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ArgocdProjectWarningClusterResourcesAllowedVariant data() {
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
            ClusterResourcesAllowed that = (ClusterResourcesAllowed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ClusterResourcesAllowed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitClusterResourcesAllowed(data);
        }
    }

    /** The {@code project_unreadable} variant. */
    @JsonTypeName("project_unreadable")
    public static final class ProjectUnreadable extends ArgocdProjectWarning {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ArgocdProjectWarningProjectUnreadableVariant data;

        private ProjectUnreadable() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ProjectUnreadable(ArgocdProjectWarningProjectUnreadableVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ProjectUnreadable of(ArgocdProjectWarningProjectUnreadableVariant data) {
            return new ProjectUnreadable(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "project_unreadable";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ArgocdProjectWarningProjectUnreadableVariant data() {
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
            ProjectUnreadable that = (ProjectUnreadable) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ProjectUnreadable{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitProjectUnreadable(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends ArgocdProjectWarning {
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
