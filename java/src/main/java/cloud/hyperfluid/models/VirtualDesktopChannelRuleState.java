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

/**
 * One side of a change of an organization's channel rule: the rights (grant names) and the limits
 * it allows.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VirtualDesktopChannelRuleState {
    @JsonProperty("clipboard_max_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> clipboardMaxBytes = JsonField.missing();

    @JsonProperty("file_extensions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> fileExtensions = JsonField.missing();

    @JsonProperty("file_max_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> fileMaxBytes = JsonField.missing();

    @JsonProperty("rights")
    private List<String> rights;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualDesktopChannelRuleState() {}

    private VirtualDesktopChannelRuleState(Builder builder) {
        this.clipboardMaxBytes = builder.clipboardMaxBytes;
        this.fileExtensions = builder.fileExtensions.map(Utils::copyList);
        this.fileMaxBytes = builder.fileMaxBytes;
        this.rights = Utils.copyList(builder.rights);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualDesktopChannelRuleState}.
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
        builder.clipboardMaxBytes = clipboardMaxBytes;
        builder.fileExtensions = fileExtensions.map(Utils::mutableList);
        builder.fileMaxBytes = fileMaxBytes;
        builder.rights = Utils.mutableList(rights);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Largest clipboard transfer, bytes; absent = Bluewarp's default (1 MiB).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> clipboardMaxBytes() {
        return clipboardMaxBytes.asOptional();
    }

    /**
     * Allowed file extensions; absent = any.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> fileExtensions() {
        return fileExtensions.asOptional();
    }

    /**
     * Largest file, bytes; absent = Bluewarp's default (100 MiB).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> fileMaxBytes() {
        return fileMaxBytes.asOptional();
    }

    /**
     * Grant names the organization allows (<code>clipboard_to_host</code>, <code>file_from_host
     * </code>, <code>audio_out</code>, <code>drive_to_host</code>…).
     *
     * @return the value, never null
     */
    public List<String> rights() {
        return Utils.required(rights, "rights");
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
        VirtualDesktopChannelRuleState that = (VirtualDesktopChannelRuleState) o;
        return Objects.equals(clipboardMaxBytes, that.clipboardMaxBytes)
                && Objects.equals(fileExtensions, that.fileExtensions)
                && Objects.equals(fileMaxBytes, that.fileMaxBytes)
                && Objects.equals(rights, that.rights)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clipboardMaxBytes, fileExtensions, fileMaxBytes, rights, additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualDesktopChannelRuleState{"
                + "clipboardMaxBytes="
                + clipboardMaxBytes
                + ", fileExtensions="
                + fileExtensions
                + ", fileMaxBytes="
                + fileMaxBytes
                + ", rights="
                + rights
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualDesktopChannelRuleState}. */
    public static final class Builder {
        private JsonField<Long> clipboardMaxBytes = JsonField.missing();
        private JsonField<List<String>> fileExtensions = JsonField.missing();
        private JsonField<Long> fileMaxBytes = JsonField.missing();
        private List<String> rights;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Largest clipboard transfer, bytes; absent = Bluewarp's default (1 MiB).
         *
         * @param clipboardMaxBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clipboardMaxBytes(Long clipboardMaxBytes) {
            this.clipboardMaxBytes = JsonField.ofNullable(clipboardMaxBytes);
            return this;
        }

        /**
         * Allowed file extensions; absent = any.
         *
         * @param fileExtensions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fileExtensions(List<String> fileExtensions) {
            this.fileExtensions = JsonField.ofNullable(Utils.mutableList(fileExtensions));
            return this;
        }

        /**
         * Adds an item to {@code file_extensions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFileExtensionsItem(String item) {
            List<String> items = this.fileExtensions.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.fileExtensions = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Largest file, bytes; absent = Bluewarp's default (100 MiB).
         *
         * @param fileMaxBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fileMaxBytes(Long fileMaxBytes) {
            this.fileMaxBytes = JsonField.ofNullable(fileMaxBytes);
            return this;
        }

        /**
         * Grant names the organization allows (<code>clipboard_to_host</code>, <code>file_from_host
         * </code>, <code>audio_out</code>, <code>drive_to_host</code>…).
         *
         * @param rights the value
         * @return this builder
         */
        public Builder rights(List<String> rights) {
            this.rights = Utils.mutableList(rights);
            return this;
        }

        /**
         * Adds an item to {@code rights}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRightsItem(String item) {
            if (this.rights == null) {
                this.rights = new ArrayList<>();
            }
            this.rights.add(item);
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
         * The {@code VirtualDesktopChannelRuleState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualDesktopChannelRuleState build() {
            Utils.checkRequired(rights, "rights");
            return new VirtualDesktopChannelRuleState(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualDesktopChannelRuleState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualDesktopChannelRuleState fromJson(String json) {
        return Utils.parse(json, VirtualDesktopChannelRuleState.class);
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
