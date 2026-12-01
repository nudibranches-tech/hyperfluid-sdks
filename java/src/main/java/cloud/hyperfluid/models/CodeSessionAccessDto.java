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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What the caller may do on this session.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeSessionAccessDto {
    @JsonProperty("can_delete")
    private Boolean canDelete;

    @JsonProperty("can_fork")
    private Boolean canFork;

    @JsonProperty("can_manage")
    private Boolean canManage;

    @JsonProperty("can_prompt")
    private Boolean canPrompt;

    @JsonProperty("can_read_transcript")
    private Boolean canReadTranscript;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeSessionAccessDto() {}

    private CodeSessionAccessDto(Builder builder) {
        this.canDelete = builder.canDelete;
        this.canFork = builder.canFork;
        this.canManage = builder.canManage;
        this.canPrompt = builder.canPrompt;
        this.canReadTranscript = builder.canReadTranscript;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeSessionAccessDto}.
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
        builder.canDelete = canDelete;
        builder.canFork = canFork;
        builder.canManage = canManage;
        builder.canPrompt = canPrompt;
        builder.canReadTranscript = canReadTranscript;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code can_delete} property.
     *
     * @return the value, never null
     */
    public Boolean canDelete() {
        return Utils.required(canDelete, "can_delete");
    }

    /**
     * The {@code can_fork} property.
     *
     * @return the value, never null
     */
    public Boolean canFork() {
        return Utils.required(canFork, "can_fork");
    }

    /**
     * Rename, share, suspend, open a pull request or a terminal.
     *
     * @return the value, never null
     */
    public Boolean canManage() {
        return Utils.required(canManage, "can_manage");
    }

    /**
     * Prompt, answer permissions and questions, abort, compact.
     *
     * @return the value, never null
     */
    public Boolean canPrompt() {
        return Utils.required(canPrompt, "can_prompt");
    }

    /**
     * Read the conversation, files and changes, and follow the events.
     *
     * @return the value, never null
     */
    public Boolean canReadTranscript() {
        return Utils.required(canReadTranscript, "can_read_transcript");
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
        CodeSessionAccessDto that = (CodeSessionAccessDto) o;
        return Objects.equals(canDelete, that.canDelete)
                && Objects.equals(canFork, that.canFork)
                && Objects.equals(canManage, that.canManage)
                && Objects.equals(canPrompt, that.canPrompt)
                && Objects.equals(canReadTranscript, that.canReadTranscript)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                canDelete, canFork, canManage, canPrompt, canReadTranscript, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeSessionAccessDto{"
                + "canDelete="
                + canDelete
                + ", canFork="
                + canFork
                + ", canManage="
                + canManage
                + ", canPrompt="
                + canPrompt
                + ", canReadTranscript="
                + canReadTranscript
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeSessionAccessDto}. */
    public static final class Builder {
        private Boolean canDelete;
        private Boolean canFork;
        private Boolean canManage;
        private Boolean canPrompt;
        private Boolean canReadTranscript;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code can_delete} property.
         *
         * @param canDelete the value
         * @return this builder
         */
        public Builder canDelete(Boolean canDelete) {
            this.canDelete = canDelete;
            return this;
        }

        /**
         * The {@code can_fork} property.
         *
         * @param canFork the value
         * @return this builder
         */
        public Builder canFork(Boolean canFork) {
            this.canFork = canFork;
            return this;
        }

        /**
         * Rename, share, suspend, open a pull request or a terminal.
         *
         * @param canManage the value
         * @return this builder
         */
        public Builder canManage(Boolean canManage) {
            this.canManage = canManage;
            return this;
        }

        /**
         * Prompt, answer permissions and questions, abort, compact.
         *
         * @param canPrompt the value
         * @return this builder
         */
        public Builder canPrompt(Boolean canPrompt) {
            this.canPrompt = canPrompt;
            return this;
        }

        /**
         * Read the conversation, files and changes, and follow the events.
         *
         * @param canReadTranscript the value
         * @return this builder
         */
        public Builder canReadTranscript(Boolean canReadTranscript) {
            this.canReadTranscript = canReadTranscript;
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
         * The {@code CodeSessionAccessDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeSessionAccessDto build() {
            Utils.checkRequired(canDelete, "can_delete");
            Utils.checkRequired(canFork, "can_fork");
            Utils.checkRequired(canManage, "can_manage");
            Utils.checkRequired(canPrompt, "can_prompt");
            Utils.checkRequired(canReadTranscript, "can_read_transcript");
            return new CodeSessionAccessDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeSessionAccessDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeSessionAccessDto fromJson(String json) {
        return Utils.parse(json, CodeSessionAccessDto.class);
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
