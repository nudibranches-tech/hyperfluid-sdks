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
 * Where the backup target writes to.
 *
 * <p>One of the variants below, told apart by {@code mode}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "mode",
        visible = true,
        defaultImpl = BackupTargetSourceRequest.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = BackupTargetSourceRequest.Internal.class, name = "internal"),
    @JsonSubTypes.Type(value = BackupTargetSourceRequest.External.class, name = "external")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class BackupTargetSourceRequest {

    private BackupTargetSourceRequest() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code mode} value
     */
    @JsonProperty("mode")
    public abstract String mode();

    /**
     * Whether this is the {@code internal} variant.
     *
     * @return whether it is
     */
    public final boolean isInternal() {
        return this instanceof Internal;
    }

    /**
     * This value as the {@code internal} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Internal asInternal() {
        if (this instanceof Internal) {
            return (Internal) this;
        }
        throw new IllegalStateException("not the internal variant: " + mode());
    }

    /**
     * Whether this is the {@code external} variant.
     *
     * @return whether it is
     */
    public final boolean isExternal() {
        return this instanceof External;
    }

    /**
     * This value as the {@code external} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final External asExternal() {
        if (this instanceof External) {
            return (External) this;
        }
        throw new IllegalStateException("not the external variant: " + mode());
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
        throw new IllegalStateException("not a known variant: " + mode());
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
         * Visits the {@code internal} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInternal(BackupTargetSourceRequestInternalVariant value);

        /**
         * Visits the {@code external} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitExternal(BackupTargetSourceRequestExternalVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown BackupTargetSourceRequest variant: " + value.mode());
        }
    }

    /**
     * Parse {@code json} as {@code BackupTargetSourceRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BackupTargetSourceRequest fromJson(String json) {
        return Utils.parse(json, BackupTargetSourceRequest.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code internal} variant. */
    @JsonTypeName("internal")
    public static final class Internal extends BackupTargetSourceRequest {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "mode", allowSetters = true)
        private BackupTargetSourceRequestInternalVariant data;

        private Internal() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Internal(BackupTargetSourceRequestInternalVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Internal of(BackupTargetSourceRequestInternalVariant data) {
            return new Internal(data);
        }

        @Override
        @JsonProperty("mode")
        public String mode() {
            return "internal";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public BackupTargetSourceRequestInternalVariant data() {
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
            Internal that = (Internal) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Internal{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInternal(data);
        }
    }

    /** The {@code external} variant. */
    @JsonTypeName("external")
    public static final class External extends BackupTargetSourceRequest {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "mode", allowSetters = true)
        private BackupTargetSourceRequestExternalVariant data;

        private External() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public External(BackupTargetSourceRequestExternalVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static External of(BackupTargetSourceRequestExternalVariant data) {
            return new External(data);
        }

        @Override
        @JsonProperty("mode")
        public String mode() {
            return "external";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public BackupTargetSourceRequestExternalVariant data() {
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
            External that = (External) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "External{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitExternal(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends BackupTargetSourceRequest {
        @JsonProperty("mode")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("mode")
        public String mode() {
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
