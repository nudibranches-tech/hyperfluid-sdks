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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PatchComputeDockCrdRequestBody {
    @JsonProperty("auto_suspend")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AutoSuspendInput> autoSuspend = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> enabled = JsonField.missing();

    @JsonProperty("home_size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> homeSize = JsonField.missing();

    @JsonProperty("partitions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<PartitionInput>> partitions = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tags = JsonField.missing();

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> version = JsonField.missing();

    @JsonProperty("volume_backup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchComputeDockCrdRequestBody() {}

    private PatchComputeDockCrdRequestBody(Builder builder) {
        this.autoSuspend = builder.autoSuspend;
        this.description = builder.description;
        this.enabled = builder.enabled;
        this.homeSize = builder.homeSize;
        this.partitions = builder.partitions.map(Utils::copyList);
        this.tags = builder.tags.map(Utils::copyList);
        this.version = builder.version;
        this.volumeBackup = builder.volumeBackup;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchComputeDockCrdRequestBody}.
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
        builder.autoSuspend = autoSuspend;
        builder.description = description;
        builder.enabled = enabled;
        builder.homeSize = homeSize;
        builder.partitions = partitions.map(Utils::mutableList);
        builder.tags = tags.map(Utils::mutableList);
        builder.version = version;
        builder.volumeBackup = volumeBackup;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code auto_suspend} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AutoSuspendInput> autoSuspend() {
        return autoSuspend.asOptional();
    }

    /**
     * Optional description (DB-only, not stored in CRD).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Suspend (<code>false</code>) or resume (<code>true</code>) the cluster. <code>None</code>
     * leaves it as-is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> enabled() {
        return enabled.asOptional();
    }

    /**
     * Replace the shared <code>/home</code> size (K8s <code>Quantity</code>). <code>None</code>
     * leaves it as-is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> homeSize() {
        return homeSize.asOptional();
    }

    /**
     * Replace the partition set (full replace). <code>None</code> leaves it as-is; an empty array
     * is rejected — a dock must keep at least one partition.
     *
     * <p>Note: dropping a name does NOT delete its NodeSet — the compute nodes keep running (and
     * billing) until the operator prunes the now- unreferenced NodeSet on its own schedule. The
     * response's <code>orphaned_partitions</code> lists every name this call dropped so the caller
     * never mistakes "removed from spec" for "torn down".
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<PartitionInput>> partitions() {
        return partitions.asOptional();
    }

    /**
     * User-defined tags (DB-only, not stored in CRD).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tags() {
        return tags.asOptional();
    }

    /**
     * Replace the Slinky image tag. <code>None</code> leaves it as-is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> version() {
        return version.asOptional();
    }

    /**
     * The {@code volume_backup} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VolumeBackupInput> volumeBackup() {
        return volumeBackup.asOptional();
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
        PatchComputeDockCrdRequestBody that = (PatchComputeDockCrdRequestBody) o;
        return Objects.equals(autoSuspend, that.autoSuspend)
                && Objects.equals(description, that.description)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(homeSize, that.homeSize)
                && Objects.equals(partitions, that.partitions)
                && Objects.equals(tags, that.tags)
                && Objects.equals(version, that.version)
                && Objects.equals(volumeBackup, that.volumeBackup)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoSuspend,
                description,
                enabled,
                homeSize,
                partitions,
                tags,
                version,
                volumeBackup,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchComputeDockCrdRequestBody{"
                + "autoSuspend="
                + autoSuspend
                + ", description="
                + description
                + ", enabled="
                + enabled
                + ", homeSize="
                + homeSize
                + ", partitions="
                + partitions
                + ", tags="
                + tags
                + ", version="
                + version
                + ", volumeBackup="
                + volumeBackup
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchComputeDockCrdRequestBody}. */
    public static final class Builder {
        private JsonField<AutoSuspendInput> autoSuspend = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<Boolean> enabled = JsonField.missing();
        private JsonField<String> homeSize = JsonField.missing();
        private JsonField<List<PartitionInput>> partitions = JsonField.missing();
        private JsonField<List<String>> tags = JsonField.missing();
        private JsonField<String> version = JsonField.missing();
        private JsonField<VolumeBackupInput> volumeBackup = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code auto_suspend} property.
         *
         * @param autoSuspend the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder autoSuspend(AutoSuspendInput autoSuspend) {
            this.autoSuspend = JsonField.ofNullable(autoSuspend);
            return this;
        }

        /**
         * Optional description (DB-only, not stored in CRD).
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Suspend (<code>false</code>) or resume (<code>true</code>) the cluster. <code>None</code>
         * leaves it as-is.
         *
         * @param enabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = JsonField.ofNullable(enabled);
            return this;
        }

        /**
         * Replace the shared <code>/home</code> size (K8s <code>Quantity</code>). <code>None</code>
         * leaves it as-is.
         *
         * @param homeSize the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder homeSize(String homeSize) {
            this.homeSize = JsonField.ofNullable(homeSize);
            return this;
        }

        /**
         * Replace the partition set (full replace). <code>None</code> leaves it as-is; an empty
         * array is rejected — a dock must keep at least one partition.
         *
         * <p>Note: dropping a name does NOT delete its NodeSet — the compute nodes keep running
         * (and billing) until the operator prunes the now- unreferenced NodeSet on its own
         * schedule. The response's <code>orphaned_partitions</code> lists every name this call
         * dropped so the caller never mistakes "removed from spec" for "torn down".
         *
         * @param partitions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder partitions(List<PartitionInput> partitions) {
            this.partitions = JsonField.ofNullable(Utils.mutableList(partitions));
            return this;
        }

        /**
         * Adds an item to {@code partitions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartitionsItem(PartitionInput item) {
            List<PartitionInput> items = this.partitions.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.partitions = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * User-defined tags (DB-only, not stored in CRD).
         *
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = JsonField.ofNullable(Utils.mutableList(tags));
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            List<String> items = this.tags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tags = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Replace the Slinky image tag. <code>None</code> leaves it as-is.
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(String version) {
            this.version = JsonField.ofNullable(version);
            return this;
        }

        /**
         * The {@code volume_backup} property.
         *
         * @param volumeBackup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeBackup(VolumeBackupInput volumeBackup) {
            this.volumeBackup = JsonField.ofNullable(volumeBackup);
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
         * The {@code PatchComputeDockCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchComputeDockCrdRequestBody build() {
            return new PatchComputeDockCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchComputeDockCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchComputeDockCrdRequestBody fromJson(String json) {
        return Utils.parse(json, PatchComputeDockCrdRequestBody.class);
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
