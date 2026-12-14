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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A Staging or Production place that stopped running, with what it left behind.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DecommissionView {
    @JsonProperty("backups")
    private List<FinalBackupView> backups;

    @JsonProperty("confirm_text")
    private String confirmText;

    @JsonProperty("data_deleted_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> dataDeletedAt = JsonField.missing();

    @JsonProperty("data_deleted_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> dataDeletedBy = JsonField.missing();

    @JsonProperty("decommissioned_at")
    private OffsetDateTime decommissionedAt;

    @JsonProperty("decommissioned_by")
    private UUID decommissionedBy;

    @JsonProperty("deletion")
    private DataDeletionGate deletion;

    @JsonProperty("detached")
    private List<PlaceResourceView> detached;

    @JsonProperty("release_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> releaseId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DecommissionView() {}

    private DecommissionView(Builder builder) {
        this.backups = Utils.copyList(builder.backups);
        this.confirmText = builder.confirmText;
        this.dataDeletedAt = builder.dataDeletedAt;
        this.dataDeletedBy = builder.dataDeletedBy;
        this.decommissionedAt = builder.decommissionedAt;
        this.decommissionedBy = builder.decommissionedBy;
        this.deletion = builder.deletion;
        this.detached = Utils.copyList(builder.detached);
        this.releaseId = builder.releaseId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DecommissionView}.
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
        builder.backups = Utils.mutableList(backups);
        builder.confirmText = confirmText;
        builder.dataDeletedAt = dataDeletedAt;
        builder.dataDeletedBy = dataDeletedBy;
        builder.decommissionedAt = decommissionedAt;
        builder.decommissionedBy = decommissionedBy;
        builder.deletion = deletion;
        builder.detached = Utils.mutableList(detached);
        builder.releaseId = releaseId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code backups} property.
     *
     * @return the value, never null
     */
    public List<FinalBackupView> backups() {
        return Utils.required(backups, "backups");
    }

    /**
     * What to type to confirm: <code>&lt;product slug&gt;/&lt;environment&gt;</code>.
     *
     * @return the value, never null
     */
    public String confirmText() {
        return Utils.required(confirmText, "confirm_text");
    }

    /**
     * The {@code data_deleted_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> dataDeletedAt() {
        return dataDeletedAt.asOptional();
    }

    /**
     * The {@code data_deleted_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> dataDeletedBy() {
        return dataDeletedBy.asOptional();
    }

    /**
     * The {@code decommissioned_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime decommissionedAt() {
        return Utils.required(decommissionedAt, "decommissioned_at");
    }

    /**
     * The {@code decommissioned_by} property.
     *
     * @return the value, never null
     */
    public UUID decommissionedBy() {
        return Utils.required(decommissionedBy, "decommissioned_by");
    }

    /**
     * The {@code deletion} property.
     *
     * @return the value, never null
     */
    public DataDeletionGate deletion() {
        return Utils.required(deletion, "deletion");
    }

    /**
     * The databases, buckets and secrets it keeps, detached, until "Delete data".
     *
     * @return the value, never null
     */
    public List<PlaceResourceView> detached() {
        return Utils.required(detached, "detached");
    }

    /**
     * The release it ran when it stopped.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> releaseId() {
        return releaseId.asOptional();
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
        DecommissionView that = (DecommissionView) o;
        return Objects.equals(backups, that.backups)
                && Objects.equals(confirmText, that.confirmText)
                && Objects.equals(dataDeletedAt, that.dataDeletedAt)
                && Objects.equals(dataDeletedBy, that.dataDeletedBy)
                && Objects.equals(decommissionedAt, that.decommissionedAt)
                && Objects.equals(decommissionedBy, that.decommissionedBy)
                && Objects.equals(deletion, that.deletion)
                && Objects.equals(detached, that.detached)
                && Objects.equals(releaseId, that.releaseId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backups,
                confirmText,
                dataDeletedAt,
                dataDeletedBy,
                decommissionedAt,
                decommissionedBy,
                deletion,
                detached,
                releaseId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DecommissionView{"
                + "backups="
                + backups
                + ", confirmText="
                + confirmText
                + ", dataDeletedAt="
                + dataDeletedAt
                + ", dataDeletedBy="
                + dataDeletedBy
                + ", decommissionedAt="
                + decommissionedAt
                + ", decommissionedBy="
                + decommissionedBy
                + ", deletion="
                + deletion
                + ", detached="
                + detached
                + ", releaseId="
                + releaseId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DecommissionView}. */
    public static final class Builder {
        private List<FinalBackupView> backups;
        private String confirmText;
        private JsonField<OffsetDateTime> dataDeletedAt = JsonField.missing();
        private JsonField<UUID> dataDeletedBy = JsonField.missing();
        private OffsetDateTime decommissionedAt;
        private UUID decommissionedBy;
        private DataDeletionGate deletion;
        private List<PlaceResourceView> detached;
        private JsonField<UUID> releaseId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code backups} property.
         *
         * @param backups the value
         * @return this builder
         */
        public Builder backups(List<FinalBackupView> backups) {
            this.backups = Utils.mutableList(backups);
            return this;
        }

        /**
         * Adds an item to {@code backups}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBackupsItem(FinalBackupView item) {
            if (this.backups == null) {
                this.backups = new ArrayList<>();
            }
            this.backups.add(item);
            return this;
        }

        /**
         * What to type to confirm: <code>&lt;product slug&gt;/&lt;environment&gt;</code>.
         *
         * @param confirmText the value
         * @return this builder
         */
        public Builder confirmText(String confirmText) {
            this.confirmText = confirmText;
            return this;
        }

        /**
         * The {@code data_deleted_at} property.
         *
         * @param dataDeletedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataDeletedAt(OffsetDateTime dataDeletedAt) {
            this.dataDeletedAt = JsonField.ofNullable(dataDeletedAt);
            return this;
        }

        /**
         * The {@code data_deleted_by} property.
         *
         * @param dataDeletedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataDeletedBy(UUID dataDeletedBy) {
            this.dataDeletedBy = JsonField.ofNullable(dataDeletedBy);
            return this;
        }

        /**
         * The {@code decommissioned_at} property.
         *
         * @param decommissionedAt the value
         * @return this builder
         */
        public Builder decommissionedAt(OffsetDateTime decommissionedAt) {
            this.decommissionedAt = decommissionedAt;
            return this;
        }

        /**
         * The {@code decommissioned_by} property.
         *
         * @param decommissionedBy the value
         * @return this builder
         */
        public Builder decommissionedBy(UUID decommissionedBy) {
            this.decommissionedBy = decommissionedBy;
            return this;
        }

        /**
         * The {@code deletion} property.
         *
         * @param deletion the value
         * @return this builder
         */
        public Builder deletion(DataDeletionGate deletion) {
            this.deletion = deletion;
            return this;
        }

        /**
         * The databases, buckets and secrets it keeps, detached, until "Delete data".
         *
         * @param detached the value
         * @return this builder
         */
        public Builder detached(List<PlaceResourceView> detached) {
            this.detached = Utils.mutableList(detached);
            return this;
        }

        /**
         * Adds an item to {@code detached}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDetachedItem(PlaceResourceView item) {
            if (this.detached == null) {
                this.detached = new ArrayList<>();
            }
            this.detached.add(item);
            return this;
        }

        /**
         * The release it ran when it stopped.
         *
         * @param releaseId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder releaseId(UUID releaseId) {
            this.releaseId = JsonField.ofNullable(releaseId);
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
         * The {@code DecommissionView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DecommissionView build() {
            Utils.checkRequired(backups, "backups");
            Utils.checkRequired(confirmText, "confirm_text");
            Utils.checkRequired(decommissionedAt, "decommissioned_at");
            Utils.checkRequired(decommissionedBy, "decommissioned_by");
            Utils.checkRequired(deletion, "deletion");
            Utils.checkRequired(detached, "detached");
            return new DecommissionView(this);
        }
    }

    /**
     * Parse {@code json} as {@code DecommissionView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DecommissionView fromJson(String json) {
        return Utils.parse(json, DecommissionView.class);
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
