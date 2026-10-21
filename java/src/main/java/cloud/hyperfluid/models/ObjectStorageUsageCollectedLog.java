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
import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Audit payload for one usage sweep over one organization's buckets on one backend. It names who
 * read (the collector's principal), where (the backend and its driver), how much (buckets read, and
 * those whose read failed) and when; never a bucket's content, key or credential.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ObjectStorageUsageCollectedLog {
    @JsonProperty("backend")
    private String backend;

    @JsonProperty("buckets_failed")
    private Integer bucketsFailed;

    @JsonProperty("buckets_read")
    private Integer bucketsRead;

    @JsonProperty("driver")
    private String driver;

    @JsonProperty("finished_at")
    private OffsetDateTime finishedAt;

    @JsonProperty("principal")
    private String principal;

    @JsonProperty("started_at")
    private OffsetDateTime startedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ObjectStorageUsageCollectedLog() {}

    private ObjectStorageUsageCollectedLog(Builder builder) {
        this.backend = builder.backend;
        this.bucketsFailed = builder.bucketsFailed;
        this.bucketsRead = builder.bucketsRead;
        this.driver = builder.driver;
        this.finishedAt = builder.finishedAt;
        this.principal = builder.principal;
        this.startedAt = builder.startedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ObjectStorageUsageCollectedLog}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.backend = backend;
        builder.bucketsFailed = bucketsFailed;
        builder.bucketsRead = bucketsRead;
        builder.driver = driver;
        builder.finishedAt = finishedAt;
        builder.principal = principal;
        builder.startedAt = startedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The <code>ObjectStorageBackend</code> (the zone id) the buckets live on.
     *
     * @return the value, never null
     */
    public String backend() {
        return Utils.required(backend, "backend");
    }

    /**
     * Buckets whose read failed (nothing recorded for them this sweep).
     *
     * @return the value, never null
     */
    public Integer bucketsFailed() {
        return Utils.required(bucketsFailed, "buckets_failed");
    }

    /**
     * Buckets whose usage was read and recorded.
     *
     * @return the value, never null
     */
    public Integer bucketsRead() {
        return Utils.required(bucketsRead, "buckets_read");
    }

    /**
     * <code>cephRgw</code> or <code>s3</code>.
     *
     * @return the value, never null
     */
    public String driver() {
        return Utils.required(driver, "driver");
    }

    /**
     * The {@code finished_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime finishedAt() {
        return Utils.required(finishedAt, "finished_at");
    }

    /**
     * Always [<code>OBJECT_STORAGE_USAGE_COLLECTOR_PRINCIPAL</code>].
     *
     * @return the value, never null
     */
    public String principal() {
        return Utils.required(principal, "principal");
    }

    /**
     * The {@code started_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime startedAt() {
        return Utils.required(startedAt, "started_at");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ObjectStorageUsageCollectedLog that = (ObjectStorageUsageCollectedLog) o;
        return Objects.equals(backend, that.backend)
                && Objects.equals(bucketsFailed, that.bucketsFailed)
                && Objects.equals(bucketsRead, that.bucketsRead)
                && Objects.equals(driver, that.driver)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(principal, that.principal)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backend,
                bucketsFailed,
                bucketsRead,
                driver,
                finishedAt,
                principal,
                startedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ObjectStorageUsageCollectedLog{"
                + "backend="
                + backend
                + ", bucketsFailed="
                + bucketsFailed
                + ", bucketsRead="
                + bucketsRead
                + ", driver="
                + driver
                + ", finishedAt="
                + finishedAt
                + ", principal="
                + principal
                + ", startedAt="
                + startedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ObjectStorageUsageCollectedLog}. */
    public static final class Builder {
        private String backend;
        private Integer bucketsFailed;
        private Integer bucketsRead;
        private String driver;
        private OffsetDateTime finishedAt;
        private String principal;
        private OffsetDateTime startedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The <code>ObjectStorageBackend</code> (the zone id) the buckets live on.
         *
         * @param backend the value
         * @return this builder
         */
        public Builder backend(String backend) {
            this.backend = backend;
            return this;
        }

        /**
         * Buckets whose read failed (nothing recorded for them this sweep).
         *
         * @param bucketsFailed the value
         * @return this builder
         */
        public Builder bucketsFailed(Integer bucketsFailed) {
            this.bucketsFailed = bucketsFailed;
            return this;
        }

        /**
         * Buckets whose usage was read and recorded.
         *
         * @param bucketsRead the value
         * @return this builder
         */
        public Builder bucketsRead(Integer bucketsRead) {
            this.bucketsRead = bucketsRead;
            return this;
        }

        /**
         * <code>cephRgw</code> or <code>s3</code>.
         *
         * @param driver the value
         * @return this builder
         */
        public Builder driver(String driver) {
            this.driver = driver;
            return this;
        }

        /**
         * The {@code finished_at} property.
         *
         * @param finishedAt the value
         * @return this builder
         */
        public Builder finishedAt(OffsetDateTime finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }

        /**
         * Always [<code>OBJECT_STORAGE_USAGE_COLLECTOR_PRINCIPAL</code>].
         *
         * @param principal the value
         * @return this builder
         */
        public Builder principal(String principal) {
            this.principal = principal;
            return this;
        }

        /**
         * The {@code started_at} property.
         *
         * @param startedAt the value
         * @return this builder
         */
        public Builder startedAt(OffsetDateTime startedAt) {
            this.startedAt = startedAt;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code ObjectStorageUsageCollectedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ObjectStorageUsageCollectedLog build() {
            Utils.checkRequired(backend, "backend");
            Utils.checkRequired(bucketsFailed, "buckets_failed");
            Utils.checkRequired(bucketsRead, "buckets_read");
            Utils.checkRequired(driver, "driver");
            Utils.checkRequired(finishedAt, "finished_at");
            Utils.checkRequired(principal, "principal");
            Utils.checkRequired(startedAt, "started_at");
            return new ObjectStorageUsageCollectedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ObjectStorageUsageCollectedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ObjectStorageUsageCollectedLog fromJson(String json) {
        return Utils.parse(json, ObjectStorageUsageCollectedLog.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
