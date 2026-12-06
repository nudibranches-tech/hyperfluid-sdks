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
 * S3 source configuration for S3-to-S3 copy.
 *
 * <p>Two variants are accepted:
 *
 * <p>* **<code>DataContainer</code>** (legacy) — a <code>DataContainerBucket</code> UUID from
 * Postgres. Behaves identically to <code>FileSorterSourceConfig::DataContainer</code>.
 *
 * <p>* **<code>HarborBucket</code>** (ADR-0008) — an <code>HFBucket</code> CRD name under a Harbor
 * UUID. The bucket must exist and be Ready. No legacy fallback.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = CopyS3SourceConfig.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = CopyS3SourceConfig.DataContainer.class, name = "data_container"),
    @JsonSubTypes.Type(value = CopyS3SourceConfig.HarborBucket.class, name = "harbor_bucket"),
    @JsonSubTypes.Type(value = CopyS3SourceConfig.ExternalS3.class, name = "external_s3")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class CopyS3SourceConfig {

    private CopyS3SourceConfig() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code data_container} variant.
     *
     * @return whether it is
     */
    public final boolean isDataContainer() {
        return this instanceof DataContainer;
    }

    /**
     * This value as the {@code data_container} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final DataContainer asDataContainer() {
        if (this instanceof DataContainer) {
            return (DataContainer) this;
        }
        throw new IllegalStateException("not the data_container variant: " + type());
    }

    /**
     * Whether this is the {@code harbor_bucket} variant.
     *
     * @return whether it is
     */
    public final boolean isHarborBucket() {
        return this instanceof HarborBucket;
    }

    /**
     * This value as the {@code harbor_bucket} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final HarborBucket asHarborBucket() {
        if (this instanceof HarborBucket) {
            return (HarborBucket) this;
        }
        throw new IllegalStateException("not the harbor_bucket variant: " + type());
    }

    /**
     * Whether this is the {@code external_s3} variant.
     *
     * @return whether it is
     */
    public final boolean isExternalS3() {
        return this instanceof ExternalS3;
    }

    /**
     * This value as the {@code external_s3} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ExternalS3 asExternalS3() {
        if (this instanceof ExternalS3) {
            return (ExternalS3) this;
        }
        throw new IllegalStateException("not the external_s3 variant: " + type());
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
         * Visits the {@code data_container} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDataContainer(CopyS3SourceConfigDataContainerVariant value);

        /**
         * Visits the {@code harbor_bucket} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitHarborBucket(CopyS3SourceConfigHarborBucketVariant value);

        /**
         * Visits the {@code external_s3} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitExternalS3(CopyS3SourceConfigExternalS3Variant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown CopyS3SourceConfig variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code CopyS3SourceConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CopyS3SourceConfig fromJson(String json) {
        return Utils.parse(json, CopyS3SourceConfig.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code data_container} variant. */
    @JsonTypeName("data_container")
    public static final class DataContainer extends CopyS3SourceConfig {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CopyS3SourceConfigDataContainerVariant data;

        private DataContainer() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public DataContainer(CopyS3SourceConfigDataContainerVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static DataContainer of(CopyS3SourceConfigDataContainerVariant data) {
            return new DataContainer(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "data_container";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CopyS3SourceConfigDataContainerVariant data() {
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
            DataContainer that = (DataContainer) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "DataContainer{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDataContainer(data);
        }
    }

    /** The {@code harbor_bucket} variant. */
    @JsonTypeName("harbor_bucket")
    public static final class HarborBucket extends CopyS3SourceConfig {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CopyS3SourceConfigHarborBucketVariant data;

        private HarborBucket() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public HarborBucket(CopyS3SourceConfigHarborBucketVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static HarborBucket of(CopyS3SourceConfigHarborBucketVariant data) {
            return new HarborBucket(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "harbor_bucket";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CopyS3SourceConfigHarborBucketVariant data() {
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
            HarborBucket that = (HarborBucket) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "HarborBucket{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitHarborBucket(data);
        }
    }

    /** The {@code external_s3} variant. */
    @JsonTypeName("external_s3")
    public static final class ExternalS3 extends CopyS3SourceConfig {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CopyS3SourceConfigExternalS3Variant data;

        private ExternalS3() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ExternalS3(CopyS3SourceConfigExternalS3Variant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ExternalS3 of(CopyS3SourceConfigExternalS3Variant data) {
            return new ExternalS3(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "external_s3";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CopyS3SourceConfigExternalS3Variant data() {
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
            ExternalS3 that = (ExternalS3) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ExternalS3{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitExternalS3(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends CopyS3SourceConfig {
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
