// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/**
 * Audit payload for one bucket of one replication run: who read (the Replication Manager's
 * principal), which bucket, what reached the backup target and when; never an object key, its
 * content or a credential.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ObjectStorageReplicatedLog {
    @JsonProperty("bucket")
    private String bucket;

    @JsonProperty("bytes_copied")
    private Long bytesCopied;

    @JsonProperty("complete")
    private Boolean complete;

    @JsonProperty("consistent_as_of")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> consistentAsOf = JsonField.missing();

    @JsonProperty("delete_markers")
    private Long deleteMarkers;

    @JsonProperty("denied")
    private Boolean denied;

    @JsonProperty("failures")
    private Long failures;

    @JsonProperty("finished_at")
    private OffsetDateTime finishedAt;

    @JsonProperty("objects_copied")
    private Long objectsCopied;

    @JsonProperty("principal")
    private String principal;

    @JsonProperty("run")
    private String run;

    @JsonProperty("started_at")
    private OffsetDateTime startedAt;

    @JsonProperty("zone")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> zone = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ObjectStorageReplicatedLog() {}

    private ObjectStorageReplicatedLog(Builder builder) {
        this.bucket = builder.bucket;
        this.bytesCopied = builder.bytesCopied;
        this.complete = builder.complete;
        this.consistentAsOf = builder.consistentAsOf;
        this.deleteMarkers = builder.deleteMarkers;
        this.denied = builder.denied;
        this.failures = builder.failures;
        this.finishedAt = builder.finishedAt;
        this.objectsCopied = builder.objectsCopied;
        this.principal = builder.principal;
        this.run = builder.run;
        this.startedAt = builder.startedAt;
        this.zone = builder.zone;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ObjectStorageReplicatedLog}.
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
        builder.bucket = bucket;
        builder.bytesCopied = bytesCopied;
        builder.complete = complete;
        builder.consistentAsOf = consistentAsOf;
        builder.deleteMarkers = deleteMarkers;
        builder.denied = denied;
        builder.failures = failures;
        builder.finishedAt = finishedAt;
        builder.objectsCopied = objectsCopied;
        builder.principal = principal;
        builder.run = run;
        builder.startedAt = startedAt;
        builder.zone = zone;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>&lt;namespace&gt;/&lt;HFBucket name&gt;</code>, or the audit lakehouse bucket's name.
     *
     * @return the value, never null
     */
    public String bucket() {
        return Utils.required(bucket, "bucket");
    }

    /**
     * The {@code bytes_copied} property.
     *
     * @return the value, never null
     */
    public Long bytesCopied() {
        return Utils.required(bytesCopied, "bytes_copied");
    }

    /**
     * Every step ran without a failure before the run's deadline.
     *
     * @return the value, never null
     */
    public Boolean complete() {
        return Utils.required(complete, "complete");
    }

    /**
     * The copy holds every object written before this, when <code>complete</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> consistentAsOf() {
        return consistentAsOf.asOptional();
    }

    /**
     * The {@code delete_markers} property.
     *
     * @return the value, never null
     */
    public Long deleteMarkers() {
        return Utils.required(deleteMarkers, "delete_markers");
    }

    /**
     * A failure was a 403: something denies the principal this bucket.
     *
     * @return the value, never null
     */
    public Boolean denied() {
        return Utils.required(denied, "denied");
    }

    /**
     * The {@code failures} property.
     *
     * @return the value, never null
     */
    public Long failures() {
        return Utils.required(failures, "failures");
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
     * The {@code objects_copied} property.
     *
     * @return the value, never null
     */
    public Long objectsCopied() {
        return Utils.required(objectsCopied, "objects_copied");
    }

    /**
     * Always [<code>OBJECT_REPLICATION_PRINCIPAL</code>].
     *
     * @return the value, never null
     */
    public String principal() {
        return Utils.required(principal, "principal");
    }

    /**
     * The run's Job name.
     *
     * @return the value, never null
     */
    public String run() {
        return Utils.required(run, "run");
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
     * The {@code zone} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> zone() {
        return zone.asOptional();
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
        ObjectStorageReplicatedLog that = (ObjectStorageReplicatedLog) o;
        return Objects.equals(bucket, that.bucket)
                && Objects.equals(bytesCopied, that.bytesCopied)
                && Objects.equals(complete, that.complete)
                && Objects.equals(consistentAsOf, that.consistentAsOf)
                && Objects.equals(deleteMarkers, that.deleteMarkers)
                && Objects.equals(denied, that.denied)
                && Objects.equals(failures, that.failures)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(objectsCopied, that.objectsCopied)
                && Objects.equals(principal, that.principal)
                && Objects.equals(run, that.run)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(zone, that.zone)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucket,
                bytesCopied,
                complete,
                consistentAsOf,
                deleteMarkers,
                denied,
                failures,
                finishedAt,
                objectsCopied,
                principal,
                run,
                startedAt,
                zone,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ObjectStorageReplicatedLog{"
                + "bucket="
                + bucket
                + ", bytesCopied="
                + bytesCopied
                + ", complete="
                + complete
                + ", consistentAsOf="
                + consistentAsOf
                + ", deleteMarkers="
                + deleteMarkers
                + ", denied="
                + denied
                + ", failures="
                + failures
                + ", finishedAt="
                + finishedAt
                + ", objectsCopied="
                + objectsCopied
                + ", principal="
                + principal
                + ", run="
                + run
                + ", startedAt="
                + startedAt
                + ", zone="
                + zone
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ObjectStorageReplicatedLog}. */
    public static final class Builder {
        private String bucket;
        private Long bytesCopied;
        private Boolean complete;
        private JsonField<OffsetDateTime> consistentAsOf = JsonField.missing();
        private Long deleteMarkers;
        private Boolean denied;
        private Long failures;
        private OffsetDateTime finishedAt;
        private Long objectsCopied;
        private String principal;
        private String run;
        private OffsetDateTime startedAt;
        private JsonField<String> zone = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>&lt;namespace&gt;/&lt;HFBucket name&gt;</code>, or the audit lakehouse bucket's
         * name.
         *
         * @param bucket the value
         * @return this builder
         */
        public Builder bucket(String bucket) {
            this.bucket = bucket;
            return this;
        }

        /**
         * The {@code bytes_copied} property.
         *
         * @param bytesCopied the value
         * @return this builder
         */
        public Builder bytesCopied(Long bytesCopied) {
            this.bytesCopied = bytesCopied;
            return this;
        }

        /**
         * Every step ran without a failure before the run's deadline.
         *
         * @param complete the value
         * @return this builder
         */
        public Builder complete(Boolean complete) {
            this.complete = complete;
            return this;
        }

        /**
         * The copy holds every object written before this, when <code>complete</code>.
         *
         * @param consistentAsOf the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder consistentAsOf(OffsetDateTime consistentAsOf) {
            this.consistentAsOf = JsonField.ofNullable(consistentAsOf);
            return this;
        }

        /**
         * The {@code delete_markers} property.
         *
         * @param deleteMarkers the value
         * @return this builder
         */
        public Builder deleteMarkers(Long deleteMarkers) {
            this.deleteMarkers = deleteMarkers;
            return this;
        }

        /**
         * A failure was a 403: something denies the principal this bucket.
         *
         * @param denied the value
         * @return this builder
         */
        public Builder denied(Boolean denied) {
            this.denied = denied;
            return this;
        }

        /**
         * The {@code failures} property.
         *
         * @param failures the value
         * @return this builder
         */
        public Builder failures(Long failures) {
            this.failures = failures;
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
         * The {@code objects_copied} property.
         *
         * @param objectsCopied the value
         * @return this builder
         */
        public Builder objectsCopied(Long objectsCopied) {
            this.objectsCopied = objectsCopied;
            return this;
        }

        /**
         * Always [<code>OBJECT_REPLICATION_PRINCIPAL</code>].
         *
         * @param principal the value
         * @return this builder
         */
        public Builder principal(String principal) {
            this.principal = principal;
            return this;
        }

        /**
         * The run's Job name.
         *
         * @param run the value
         * @return this builder
         */
        public Builder run(String run) {
            this.run = run;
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
         * The {@code zone} property.
         *
         * @param zone the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder zone(String zone) {
            this.zone = JsonField.ofNullable(zone);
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
         * The {@code ObjectStorageReplicatedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ObjectStorageReplicatedLog build() {
            Utils.checkRequired(bucket, "bucket");
            Utils.checkRequired(bytesCopied, "bytes_copied");
            Utils.checkRequired(complete, "complete");
            Utils.checkRequired(deleteMarkers, "delete_markers");
            Utils.checkRequired(denied, "denied");
            Utils.checkRequired(failures, "failures");
            Utils.checkRequired(finishedAt, "finished_at");
            Utils.checkRequired(objectsCopied, "objects_copied");
            Utils.checkRequired(principal, "principal");
            Utils.checkRequired(run, "run");
            Utils.checkRequired(startedAt, "started_at");
            return new ObjectStorageReplicatedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ObjectStorageReplicatedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ObjectStorageReplicatedLog fromJson(String json) {
        return Utils.parse(json, ObjectStorageReplicatedLog.class);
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
