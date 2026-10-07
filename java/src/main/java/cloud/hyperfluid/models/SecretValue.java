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
 * One of the variants below, told apart by {@code type}. A value this version of the SDK does not
 * know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = SecretValue.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = SecretValue.Plaintext.class, name = "plaintext"),
    @JsonSubTypes.Type(value = SecretValue.Json.class, name = "json"),
    @JsonSubTypes.Type(value = SecretValue.OciRegistryConfig.class, name = "oci_registry_config")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class SecretValue {

    private SecretValue() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code plaintext} variant.
     *
     * @return whether it is
     */
    public final boolean isPlaintext() {
        return this instanceof Plaintext;
    }

    /**
     * This value as the {@code plaintext} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Plaintext asPlaintext() {
        if (this instanceof Plaintext) {
            return (Plaintext) this;
        }
        throw new IllegalStateException("not the plaintext variant: " + type());
    }

    /**
     * Whether this is the {@code json} variant.
     *
     * @return whether it is
     */
    public final boolean isJson() {
        return this instanceof Json;
    }

    /**
     * This value as the {@code json} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Json asJson() {
        if (this instanceof Json) {
            return (Json) this;
        }
        throw new IllegalStateException("not the json variant: " + type());
    }

    /**
     * Whether this is the {@code oci_registry_config} variant.
     *
     * @return whether it is
     */
    public final boolean isOciRegistryConfig() {
        return this instanceof OciRegistryConfig;
    }

    /**
     * This value as the {@code oci_registry_config} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final OciRegistryConfig asOciRegistryConfig() {
        if (this instanceof OciRegistryConfig) {
            return (OciRegistryConfig) this;
        }
        throw new IllegalStateException("not the oci_registry_config variant: " + type());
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
        throw new IllegalStateException("not a known variant: " + type());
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
         * Visits the {@code plaintext} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPlaintext(SecretValuePlaintextVariant value);

        /**
         * Visits the {@code json} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitJson(SecretValueJsonVariant value);

        /**
         * Visits the {@code oci_registry_config} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitOciRegistryConfig(SecretValueOciRegistryConfigVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown SecretValue variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code SecretValue}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SecretValue fromJson(String json) {
        return Utils.parse(json, SecretValue.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code plaintext} variant. */
    @JsonTypeName("plaintext")
    public static final class Plaintext extends SecretValue {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SecretValuePlaintextVariant data;

        private Plaintext() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Plaintext(SecretValuePlaintextVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Plaintext of(SecretValuePlaintextVariant data) {
            return new Plaintext(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "plaintext";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SecretValuePlaintextVariant data() {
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
            Plaintext that = (Plaintext) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Plaintext{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPlaintext(data);
        }
    }

    /** The {@code json} variant. */
    @JsonTypeName("json")
    public static final class Json extends SecretValue {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SecretValueJsonVariant data;

        private Json() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Json(SecretValueJsonVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Json of(SecretValueJsonVariant data) {
            return new Json(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "json";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SecretValueJsonVariant data() {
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
            Json that = (Json) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Json{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitJson(data);
        }
    }

    /** The {@code oci_registry_config} variant. */
    @JsonTypeName("oci_registry_config")
    public static final class OciRegistryConfig extends SecretValue {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SecretValueOciRegistryConfigVariant data;

        private OciRegistryConfig() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public OciRegistryConfig(SecretValueOciRegistryConfigVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static OciRegistryConfig of(SecretValueOciRegistryConfigVariant data) {
            return new OciRegistryConfig(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "oci_registry_config";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SecretValueOciRegistryConfigVariant data() {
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
            OciRegistryConfig that = (OciRegistryConfig) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "OciRegistryConfig{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitOciRegistryConfig(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends SecretValue {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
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
