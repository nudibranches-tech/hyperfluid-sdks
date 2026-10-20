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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Current state of a Git image source. History lives in the console database, never here.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ImageSourceStatus {
    @JsonProperty("available")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AvailableImage> available = JsonField.missing();

    @JsonProperty("entryHash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> entryHash = JsonField.missing();

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("etag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> etag = JsonField.missing();

    @JsonProperty("fileSha")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> fileSha = JsonField.missing();

    @JsonProperty("lastAppliedAt")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastAppliedAt = JsonField.missing();

    @JsonProperty("lastAttemptAt")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastAttemptAt = JsonField.missing();

    @JsonProperty("lastObservedCheckRequestedAt")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastObservedCheckRequestedAt = JsonField.missing();

    @JsonProperty("lastObservedSyncRequestedAt")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastObservedSyncRequestedAt = JsonField.missing();

    @JsonProperty("lastSyncedAt")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastSyncedAt = JsonField.missing();

    @JsonProperty("resolved")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResolvedImage> resolved = JsonField.missing();

    @JsonProperty("resolvedRef")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resolvedRef = JsonField.missing();

    @JsonProperty("revision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> revision = JsonField.missing();

    @JsonProperty("syncPolicyReason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> syncPolicyReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ImageSourceStatus() {}

    private ImageSourceStatus(Builder builder) {
        this.available = builder.available;
        this.entryHash = builder.entryHash;
        this.error = builder.error;
        this.etag = builder.etag;
        this.fileSha = builder.fileSha;
        this.lastAppliedAt = builder.lastAppliedAt;
        this.lastAttemptAt = builder.lastAttemptAt;
        this.lastObservedCheckRequestedAt = builder.lastObservedCheckRequestedAt;
        this.lastObservedSyncRequestedAt = builder.lastObservedSyncRequestedAt;
        this.lastSyncedAt = builder.lastSyncedAt;
        this.resolved = builder.resolved;
        this.resolvedRef = builder.resolvedRef;
        this.revision = builder.revision;
        this.syncPolicyReason = builder.syncPolicyReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ImageSourceStatus}.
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
        builder.available = available;
        builder.entryHash = entryHash;
        builder.error = error;
        builder.etag = etag;
        builder.fileSha = fileSha;
        builder.lastAppliedAt = lastAppliedAt;
        builder.lastAttemptAt = lastAttemptAt;
        builder.lastObservedCheckRequestedAt = lastObservedCheckRequestedAt;
        builder.lastObservedSyncRequestedAt = lastObservedSyncRequestedAt;
        builder.lastSyncedAt = lastSyncedAt;
        builder.resolved = resolved;
        builder.resolvedRef = resolvedRef;
        builder.revision = revision;
        builder.syncPolicyReason = syncPolicyReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code available} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AvailableImage> available() {
        return available.asOptional();
    }

    /**
     * sha256 of the resolved entry; only a change rolls the app out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> entryHash() {
        return entryHash.asOptional();
    }

    /**
     * Why the last check failed. Cleared by the next successful one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * ETag sent as <code>If-None-Match</code> on the next check.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> etag() {
        return etag.asOptional();
    }

    /**
     * Provider blob SHA of the whole file.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> fileSha() {
        return fileSha.asOptional();
    }

    /**
     * Last time <code>entryHash</code> changed and the app rolled out (RFC 3339).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastAppliedAt() {
        return lastAppliedAt.asOptional();
    }

    /**
     * Last check attempt (RFC 3339), successful or not.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastAttemptAt() {
        return lastAttemptAt.asOptional();
    }

    /**
     * <code>hyperfluid.nudibranches.tech/check-requested-at</code> annotation the operator last
     * acted on.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastObservedCheckRequestedAt() {
        return lastObservedCheckRequestedAt.asOptional();
    }

    /**
     * <code>hyperfluid.nudibranches.tech/sync-requested-at</code> annotation the operator last
     * acted on.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastObservedSyncRequestedAt() {
        return lastObservedSyncRequestedAt.asOptional();
    }

    /**
     * Last successful check (RFC 3339), changed or not.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastSyncedAt() {
        return lastSyncedAt.asOptional();
    }

    /**
     * The {@code resolved} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResolvedImage> resolved() {
        return resolved.asOptional();
    }

    /**
     * Branch name, or the tag the pattern selected.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resolvedRef() {
        return resolvedRef.asOptional();
    }

    /**
     * Commit the applied entry came from.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> revision() {
        return revision.asOptional();
    }

    /**
     * Why the source is checked as manual although it asks for automatic sync, e.g. the
     * organization turned automatic sync off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> syncPolicyReason() {
        return syncPolicyReason.asOptional();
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
        ImageSourceStatus that = (ImageSourceStatus) o;
        return Objects.equals(available, that.available)
                && Objects.equals(entryHash, that.entryHash)
                && Objects.equals(error, that.error)
                && Objects.equals(etag, that.etag)
                && Objects.equals(fileSha, that.fileSha)
                && Objects.equals(lastAppliedAt, that.lastAppliedAt)
                && Objects.equals(lastAttemptAt, that.lastAttemptAt)
                && Objects.equals(lastObservedCheckRequestedAt, that.lastObservedCheckRequestedAt)
                && Objects.equals(lastObservedSyncRequestedAt, that.lastObservedSyncRequestedAt)
                && Objects.equals(lastSyncedAt, that.lastSyncedAt)
                && Objects.equals(resolved, that.resolved)
                && Objects.equals(resolvedRef, that.resolvedRef)
                && Objects.equals(revision, that.revision)
                && Objects.equals(syncPolicyReason, that.syncPolicyReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                entryHash,
                error,
                etag,
                fileSha,
                lastAppliedAt,
                lastAttemptAt,
                lastObservedCheckRequestedAt,
                lastObservedSyncRequestedAt,
                lastSyncedAt,
                resolved,
                resolvedRef,
                revision,
                syncPolicyReason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ImageSourceStatus{"
                + "available="
                + available
                + ", entryHash="
                + entryHash
                + ", error="
                + error
                + ", etag="
                + etag
                + ", fileSha="
                + fileSha
                + ", lastAppliedAt="
                + lastAppliedAt
                + ", lastAttemptAt="
                + lastAttemptAt
                + ", lastObservedCheckRequestedAt="
                + lastObservedCheckRequestedAt
                + ", lastObservedSyncRequestedAt="
                + lastObservedSyncRequestedAt
                + ", lastSyncedAt="
                + lastSyncedAt
                + ", resolved="
                + resolved
                + ", resolvedRef="
                + resolvedRef
                + ", revision="
                + revision
                + ", syncPolicyReason="
                + syncPolicyReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ImageSourceStatus}. */
    public static final class Builder {
        private JsonField<AvailableImage> available = JsonField.missing();
        private JsonField<String> entryHash = JsonField.missing();
        private JsonField<String> error = JsonField.missing();
        private JsonField<String> etag = JsonField.missing();
        private JsonField<String> fileSha = JsonField.missing();
        private JsonField<String> lastAppliedAt = JsonField.missing();
        private JsonField<String> lastAttemptAt = JsonField.missing();
        private JsonField<String> lastObservedCheckRequestedAt = JsonField.missing();
        private JsonField<String> lastObservedSyncRequestedAt = JsonField.missing();
        private JsonField<String> lastSyncedAt = JsonField.missing();
        private JsonField<ResolvedImage> resolved = JsonField.missing();
        private JsonField<String> resolvedRef = JsonField.missing();
        private JsonField<String> revision = JsonField.missing();
        private JsonField<String> syncPolicyReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code available} property.
         *
         * @param available the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder available(AvailableImage available) {
            this.available = JsonField.ofNullable(available);
            return this;
        }

        /**
         * sha256 of the resolved entry; only a change rolls the app out.
         *
         * @param entryHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entryHash(String entryHash) {
            this.entryHash = JsonField.ofNullable(entryHash);
            return this;
        }

        /**
         * Why the last check failed. Cleared by the next successful one.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * ETag sent as <code>If-None-Match</code> on the next check.
         *
         * @param etag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder etag(String etag) {
            this.etag = JsonField.ofNullable(etag);
            return this;
        }

        /**
         * Provider blob SHA of the whole file.
         *
         * @param fileSha the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fileSha(String fileSha) {
            this.fileSha = JsonField.ofNullable(fileSha);
            return this;
        }

        /**
         * Last time <code>entryHash</code> changed and the app rolled out (RFC 3339).
         *
         * @param lastAppliedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastAppliedAt(String lastAppliedAt) {
            this.lastAppliedAt = JsonField.ofNullable(lastAppliedAt);
            return this;
        }

        /**
         * Last check attempt (RFC 3339), successful or not.
         *
         * @param lastAttemptAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastAttemptAt(String lastAttemptAt) {
            this.lastAttemptAt = JsonField.ofNullable(lastAttemptAt);
            return this;
        }

        /**
         * <code>hyperfluid.nudibranches.tech/check-requested-at</code> annotation the operator last
         * acted on.
         *
         * @param lastObservedCheckRequestedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastObservedCheckRequestedAt(String lastObservedCheckRequestedAt) {
            this.lastObservedCheckRequestedAt = JsonField.ofNullable(lastObservedCheckRequestedAt);
            return this;
        }

        /**
         * <code>hyperfluid.nudibranches.tech/sync-requested-at</code> annotation the operator last
         * acted on.
         *
         * @param lastObservedSyncRequestedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastObservedSyncRequestedAt(String lastObservedSyncRequestedAt) {
            this.lastObservedSyncRequestedAt = JsonField.ofNullable(lastObservedSyncRequestedAt);
            return this;
        }

        /**
         * Last successful check (RFC 3339), changed or not.
         *
         * @param lastSyncedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSyncedAt(String lastSyncedAt) {
            this.lastSyncedAt = JsonField.ofNullable(lastSyncedAt);
            return this;
        }

        /**
         * The {@code resolved} property.
         *
         * @param resolved the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resolved(ResolvedImage resolved) {
            this.resolved = JsonField.ofNullable(resolved);
            return this;
        }

        /**
         * Branch name, or the tag the pattern selected.
         *
         * @param resolvedRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resolvedRef(String resolvedRef) {
            this.resolvedRef = JsonField.ofNullable(resolvedRef);
            return this;
        }

        /**
         * Commit the applied entry came from.
         *
         * @param revision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revision(String revision) {
            this.revision = JsonField.ofNullable(revision);
            return this;
        }

        /**
         * Why the source is checked as manual although it asks for automatic sync, e.g. the
         * organization turned automatic sync off.
         *
         * @param syncPolicyReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder syncPolicyReason(String syncPolicyReason) {
            this.syncPolicyReason = JsonField.ofNullable(syncPolicyReason);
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
         * The {@code ImageSourceStatus}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ImageSourceStatus build() {
            return new ImageSourceStatus(this);
        }
    }

    /**
     * Parse {@code json} as {@code ImageSourceStatus}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ImageSourceStatus fromJson(String json) {
        return Utils.parse(json, ImageSourceStatus.class);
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
