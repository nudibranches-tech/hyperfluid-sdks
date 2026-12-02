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
 * One of the variants below, told apart by {@code kind}. A value this version of the SDK does not
 * know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = ArgocdOrigin.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = ArgocdOrigin.Standalone.class, name = "standalone"),
    @JsonSubTypes.Type(value = ArgocdOrigin.ApplicationSet.class, name = "application_set"),
    @JsonSubTypes.Type(value = ArgocdOrigin.AppOfApps.class, name = "app_of_apps")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class ArgocdOrigin {

    private ArgocdOrigin() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code standalone} variant.
     *
     * @return whether it is
     */
    public final boolean isStandalone() {
        return this instanceof Standalone;
    }

    /**
     * This value as the {@code standalone} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Standalone asStandalone() {
        if (this instanceof Standalone) {
            return (Standalone) this;
        }
        throw new IllegalStateException("not the standalone variant: " + kind());
    }

    /**
     * Whether this is the {@code application_set} variant.
     *
     * @return whether it is
     */
    public final boolean isApplicationSet() {
        return this instanceof ApplicationSet;
    }

    /**
     * This value as the {@code application_set} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ApplicationSet asApplicationSet() {
        if (this instanceof ApplicationSet) {
            return (ApplicationSet) this;
        }
        throw new IllegalStateException("not the application_set variant: " + kind());
    }

    /**
     * Whether this is the {@code app_of_apps} variant.
     *
     * @return whether it is
     */
    public final boolean isAppOfApps() {
        return this instanceof AppOfApps;
    }

    /**
     * This value as the {@code app_of_apps} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AppOfApps asAppOfApps() {
        if (this instanceof AppOfApps) {
            return (AppOfApps) this;
        }
        throw new IllegalStateException("not the app_of_apps variant: " + kind());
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
         * Visits the {@code standalone} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitStandalone(ArgocdOriginStandaloneVariant value);

        /**
         * Visits the {@code application_set} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitApplicationSet(ArgocdOriginApplicationSetVariant value);

        /**
         * Visits the {@code app_of_apps} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAppOfApps(ArgocdOriginAppOfAppsVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown ArgocdOrigin variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdOrigin}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdOrigin fromJson(String json) {
        return Utils.parse(json, ArgocdOrigin.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code standalone} variant. */
    @JsonTypeName("standalone")
    public static final class Standalone extends ArgocdOrigin {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ArgocdOriginStandaloneVariant data;

        private Standalone() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Standalone(ArgocdOriginStandaloneVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Standalone of(ArgocdOriginStandaloneVariant data) {
            return new Standalone(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "standalone";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ArgocdOriginStandaloneVariant data() {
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
            Standalone that = (Standalone) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Standalone{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitStandalone(data);
        }
    }

    /** The {@code application_set} variant. */
    @JsonTypeName("application_set")
    public static final class ApplicationSet extends ArgocdOrigin {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ArgocdOriginApplicationSetVariant data;

        private ApplicationSet() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ApplicationSet(ArgocdOriginApplicationSetVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ApplicationSet of(ArgocdOriginApplicationSetVariant data) {
            return new ApplicationSet(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "application_set";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ArgocdOriginApplicationSetVariant data() {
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
            ApplicationSet that = (ApplicationSet) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ApplicationSet{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitApplicationSet(data);
        }
    }

    /** The {@code app_of_apps} variant. */
    @JsonTypeName("app_of_apps")
    public static final class AppOfApps extends ArgocdOrigin {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private ArgocdOriginAppOfAppsVariant data;

        private AppOfApps() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AppOfApps(ArgocdOriginAppOfAppsVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AppOfApps of(ArgocdOriginAppOfAppsVariant data) {
            return new AppOfApps(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "app_of_apps";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ArgocdOriginAppOfAppsVariant data() {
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
            AppOfApps that = (AppOfApps) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AppOfApps{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAppOfApps(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends ArgocdOrigin {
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
