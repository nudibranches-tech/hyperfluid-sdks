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
 * How the browser uploads the file.
 *
 * <p>One of the variants below, told apart by {@code upload_type}. A value this version of the SDK
 * does not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "upload_type",
        visible = true,
        defaultImpl = ManagedPostgresqlImportUpload.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = ManagedPostgresqlImportUpload.Simple.class, name = "simple"),
    @JsonSubTypes.Type(value = ManagedPostgresqlImportUpload.Multipart.class, name = "multipart")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class ManagedPostgresqlImportUpload {

    private ManagedPostgresqlImportUpload() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code upload_type} value
     */
    @JsonProperty("upload_type")
    public abstract String uploadType();

    /**
     * Whether this is the {@code simple} variant.
     *
     * @return whether it is
     */
    public final boolean isSimple() {
        return this instanceof Simple;
    }

    /**
     * This value as the {@code simple} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Simple asSimple() {
        if (this instanceof Simple) {
            return (Simple) this;
        }
        throw new IllegalStateException("not the simple variant: " + uploadType());
    }

    /**
     * Whether this is the {@code multipart} variant.
     *
     * @return whether it is
     */
    public final boolean isMultipart() {
        return this instanceof Multipart;
    }

    /**
     * This value as the {@code multipart} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Multipart asMultipart() {
        if (this instanceof Multipart) {
            return (Multipart) this;
        }
        throw new IllegalStateException("not the multipart variant: " + uploadType());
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
        throw new IllegalStateException("not a known variant: " + uploadType());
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
         * Visits the {@code simple} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSimple(ManagedPostgresqlImportUploadSimpleVariant value);

        /**
         * Visits the {@code multipart} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMultipart(ManagedPostgresqlImportUploadMultipartVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown ManagedPostgresqlImportUpload variant: " + value.uploadType());
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlImportUpload}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlImportUpload fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlImportUpload.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code simple} variant. */
    @JsonTypeName("simple")
    public static final class Simple extends ManagedPostgresqlImportUpload {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "upload_type", allowSetters = true)
        private ManagedPostgresqlImportUploadSimpleVariant data;

        private Simple() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Simple(ManagedPostgresqlImportUploadSimpleVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Simple of(ManagedPostgresqlImportUploadSimpleVariant data) {
            return new Simple(data);
        }

        @Override
        @JsonProperty("upload_type")
        public String uploadType() {
            return "simple";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ManagedPostgresqlImportUploadSimpleVariant data() {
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
            Simple that = (Simple) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Simple{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSimple(data);
        }
    }

    /** The {@code multipart} variant. */
    @JsonTypeName("multipart")
    public static final class Multipart extends ManagedPostgresqlImportUpload {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "upload_type", allowSetters = true)
        private ManagedPostgresqlImportUploadMultipartVariant data;

        private Multipart() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Multipart(ManagedPostgresqlImportUploadMultipartVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Multipart of(ManagedPostgresqlImportUploadMultipartVariant data) {
            return new Multipart(data);
        }

        @Override
        @JsonProperty("upload_type")
        public String uploadType() {
            return "multipart";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ManagedPostgresqlImportUploadMultipartVariant data() {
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
            Multipart that = (Multipart) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Multipart{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMultipart(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends ManagedPostgresqlImportUpload {
        @JsonProperty("upload_type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("upload_type")
        public String uploadType() {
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
