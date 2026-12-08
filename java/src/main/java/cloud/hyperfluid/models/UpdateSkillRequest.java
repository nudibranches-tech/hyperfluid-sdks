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
 * Patch a skill. <code>name</code> is absent by design — it is immutable (it is the ConfigMap key
 * and half of the <code>&lt;registry&gt;--&lt;skill&gt;</code> identity agents resolve skills by).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateSkillRequest {
    @JsonProperty("content")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> content = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("files")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<SkillFileDto>> files = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateSkillRequest() {}

    private UpdateSkillRequest(Builder builder) {
        this.content = builder.content;
        this.description = builder.description;
        this.files = builder.files.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateSkillRequest}.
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
        builder.content = content;
        builder.description = description;
        builder.files = files.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Replaces the body when present. Never cleared: a skill with no body is not a skill.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> content() {
        return content.asOptional();
    }

    /**
     * Empty string clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Absent keeps the stored supporting files. Present REPLACES the whole set (an empty list
     * removes them all).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<SkillFileDto>> files() {
        return files.asOptional();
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
        UpdateSkillRequest that = (UpdateSkillRequest) o;
        return Objects.equals(content, that.content)
                && Objects.equals(description, that.description)
                && Objects.equals(files, that.files)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content, description, files, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateSkillRequest{"
                + "content="
                + content
                + ", description="
                + description
                + ", files="
                + files
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateSkillRequest}. */
    public static final class Builder {
        private JsonField<String> content = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<List<SkillFileDto>> files = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Replaces the body when present. Never cleared: a skill with no body is not a skill.
         *
         * @param content the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder content(String content) {
            this.content = JsonField.ofNullable(content);
            return this;
        }

        /**
         * Empty string clears it.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Absent keeps the stored supporting files. Present REPLACES the whole set (an empty list
         * removes them all).
         *
         * @param files the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder files(List<SkillFileDto> files) {
            this.files = JsonField.ofNullable(Utils.mutableList(files));
            return this;
        }

        /**
         * Adds an item to {@code files}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFilesItem(SkillFileDto item) {
            List<SkillFileDto> items = this.files.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.files = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code UpdateSkillRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateSkillRequest build() {
            return new UpdateSkillRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateSkillRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateSkillRequest fromJson(String json) {
        return Utils.parse(json, UpdateSkillRequest.class);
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
