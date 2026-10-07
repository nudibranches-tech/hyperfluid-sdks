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
 * Source for a file mount entry in the GET response.
 *
 * <p>Mirrors <code>FileMountSource</code> in the CRD model but uses a strongly-typed
 * discriminated-union shape so the UI can branch on <code>type</code> without string matching on
 * optional fields.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = FileMountSourceResponse.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = FileMountSourceResponse.Inline.class, name = "Inline"),
    @JsonSubTypes.Type(value = FileMountSourceResponse.SecretManager.class, name = "SecretManager")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class FileMountSourceResponse {

    private FileMountSourceResponse() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code Inline} variant.
     *
     * @return whether it is
     */
    public final boolean isInline() {
        return this instanceof Inline;
    }

    /**
     * This value as the {@code Inline} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Inline asInline() {
        if (this instanceof Inline) {
            return (Inline) this;
        }
        throw new IllegalStateException("not the Inline variant: " + type());
    }

    /**
     * Whether this is the {@code SecretManager} variant.
     *
     * @return whether it is
     */
    public final boolean isSecretManager() {
        return this instanceof SecretManager;
    }

    /**
     * This value as the {@code SecretManager} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SecretManager asSecretManager() {
        if (this instanceof SecretManager) {
            return (SecretManager) this;
        }
        throw new IllegalStateException("not the SecretManager variant: " + type());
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
         * Visits the {@code Inline} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInline(FileMountSourceResponseInlineVariant value);

        /**
         * Visits the {@code SecretManager} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSecretManager(FileMountSourceResponseSecretManagerVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown FileMountSourceResponse variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code FileMountSourceResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FileMountSourceResponse fromJson(String json) {
        return Utils.parse(json, FileMountSourceResponse.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code Inline} variant. */
    @JsonTypeName("Inline")
    public static final class Inline extends FileMountSourceResponse {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private FileMountSourceResponseInlineVariant data;

        private Inline() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Inline(FileMountSourceResponseInlineVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Inline of(FileMountSourceResponseInlineVariant data) {
            return new Inline(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "Inline";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public FileMountSourceResponseInlineVariant data() {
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
            Inline that = (Inline) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Inline{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInline(data);
        }
    }

    /** The {@code SecretManager} variant. */
    @JsonTypeName("SecretManager")
    public static final class SecretManager extends FileMountSourceResponse {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private FileMountSourceResponseSecretManagerVariant data;

        private SecretManager() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SecretManager(FileMountSourceResponseSecretManagerVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SecretManager of(FileMountSourceResponseSecretManagerVariant data) {
            return new SecretManager(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "SecretManager";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public FileMountSourceResponseSecretManagerVariant data() {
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
            SecretManager that = (SecretManager) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SecretManager{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSecretManager(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends FileMountSourceResponse {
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
