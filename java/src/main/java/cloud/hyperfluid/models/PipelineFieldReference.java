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
 * The Hyperfluid resource a detail field's value refers to, so the console can link to it instead
 * of printing a dead string.
 *
 * <p>Resolved on this side rather than by sniffing the rendered value: the console would otherwise
 * have to re-derive from a display string (<code>s3://bucket/prefix</code>, <code>
 * catalog.schema.table</code>) what is known exactly here, and would follow the wrong link the
 * first time a rendering changed.
 *
 * <p>Every variant carries what the console's route needs, already resolved — a table names its
 * data container by id, because that is what the catalog page is addressed by, even though the
 * executor spec only ever names its catalog.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = PipelineFieldReference.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = PipelineFieldReference.Bucket.class, name = "bucket"),
    @JsonSubTypes.Type(value = PipelineFieldReference.SharedModel.class, name = "shared_model"),
    @JsonSubTypes.Type(value = PipelineFieldReference.Table.class, name = "table"),
    @JsonSubTypes.Type(value = PipelineFieldReference.Credential.class, name = "credential")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class PipelineFieldReference {

    private PipelineFieldReference() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code bucket} variant.
     *
     * @return whether it is
     */
    public final boolean isBucket() {
        return this instanceof Bucket;
    }

    /**
     * This value as the {@code bucket} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Bucket asBucket() {
        if (this instanceof Bucket) {
            return (Bucket) this;
        }
        throw new IllegalStateException("not the bucket variant: " + kind());
    }

    /**
     * Whether this is the {@code shared_model} variant.
     *
     * @return whether it is
     */
    public final boolean isSharedModel() {
        return this instanceof SharedModel;
    }

    /**
     * This value as the {@code shared_model} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SharedModel asSharedModel() {
        if (this instanceof SharedModel) {
            return (SharedModel) this;
        }
        throw new IllegalStateException("not the shared_model variant: " + kind());
    }

    /**
     * Whether this is the {@code table} variant.
     *
     * @return whether it is
     */
    public final boolean isTable() {
        return this instanceof Table;
    }

    /**
     * This value as the {@code table} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Table asTable() {
        if (this instanceof Table) {
            return (Table) this;
        }
        throw new IllegalStateException("not the table variant: " + kind());
    }

    /**
     * Whether this is the {@code credential} variant.
     *
     * @return whether it is
     */
    public final boolean isCredential() {
        return this instanceof Credential;
    }

    /**
     * This value as the {@code credential} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Credential asCredential() {
        if (this instanceof Credential) {
            return (Credential) this;
        }
        throw new IllegalStateException("not the credential variant: " + kind());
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
         * Visits the {@code bucket} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitBucket(PipelineFieldReferenceBucketVariant value);

        /**
         * Visits the {@code shared_model} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSharedModel(PipelineFieldReferenceSharedModelVariant value);

        /**
         * Visits the {@code table} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitTable(PipelineFieldReferenceTableVariant value);

        /**
         * Visits the {@code credential} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCredential(PipelineFieldReferenceCredentialVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown PipelineFieldReference variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code PipelineFieldReference}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PipelineFieldReference fromJson(String json) {
        return Utils.parse(json, PipelineFieldReference.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code bucket} variant. */
    @JsonTypeName("bucket")
    public static final class Bucket extends PipelineFieldReference {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private PipelineFieldReferenceBucketVariant data;

        private Bucket() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Bucket(PipelineFieldReferenceBucketVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Bucket of(PipelineFieldReferenceBucketVariant data) {
            return new Bucket(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "bucket";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PipelineFieldReferenceBucketVariant data() {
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
            Bucket that = (Bucket) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Bucket{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitBucket(data);
        }
    }

    /** The {@code shared_model} variant. */
    @JsonTypeName("shared_model")
    public static final class SharedModel extends PipelineFieldReference {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private PipelineFieldReferenceSharedModelVariant data;

        private SharedModel() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SharedModel(PipelineFieldReferenceSharedModelVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SharedModel of(PipelineFieldReferenceSharedModelVariant data) {
            return new SharedModel(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "shared_model";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PipelineFieldReferenceSharedModelVariant data() {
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
            SharedModel that = (SharedModel) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SharedModel{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSharedModel(data);
        }
    }

    /** The {@code table} variant. */
    @JsonTypeName("table")
    public static final class Table extends PipelineFieldReference {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private PipelineFieldReferenceTableVariant data;

        private Table() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Table(PipelineFieldReferenceTableVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Table of(PipelineFieldReferenceTableVariant data) {
            return new Table(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "table";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PipelineFieldReferenceTableVariant data() {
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
            Table that = (Table) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Table{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitTable(data);
        }
    }

    /** The {@code credential} variant. */
    @JsonTypeName("credential")
    public static final class Credential extends PipelineFieldReference {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private PipelineFieldReferenceCredentialVariant data;

        private Credential() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Credential(PipelineFieldReferenceCredentialVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Credential of(PipelineFieldReferenceCredentialVariant data) {
            return new Credential(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "credential";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PipelineFieldReferenceCredentialVariant data() {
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
            Credential that = (Credential) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Credential{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCredential(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends PipelineFieldReference {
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
