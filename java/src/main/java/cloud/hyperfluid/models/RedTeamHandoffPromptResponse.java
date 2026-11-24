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
import java.util.UUID;

/**
 * The prompt to place in the workstation chat's composer (never sent by the console). Markdown: the
 * console's instructions, then every string the audit wrote in one fenced code block whose fence no
 * text inside can close, so the chat renders it as text.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamHandoffPromptResponse {
    @JsonProperty("finding_id")
    private UUID findingId;

    @JsonProperty("prompt")
    private String prompt;

    @JsonProperty("run_id")
    private UUID runId;

    @JsonProperty("workstation_id")
    private UUID workstationId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamHandoffPromptResponse() {}

    private RedTeamHandoffPromptResponse(Builder builder) {
        this.findingId = builder.findingId;
        this.prompt = builder.prompt;
        this.runId = builder.runId;
        this.workstationId = builder.workstationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamHandoffPromptResponse}.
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
        builder.findingId = findingId;
        builder.prompt = prompt;
        builder.runId = runId;
        builder.workstationId = workstationId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code finding_id} property.
     *
     * @return the value, never null
     */
    public UUID findingId() {
        return Utils.required(findingId, "finding_id");
    }

    /**
     * The {@code prompt} property.
     *
     * @return the value, never null
     */
    public String prompt() {
        return Utils.required(prompt, "prompt");
    }

    /**
     * The {@code run_id} property.
     *
     * @return the value, never null
     */
    public UUID runId() {
        return Utils.required(runId, "run_id");
    }

    /**
     * The {@code workstation_id} property.
     *
     * @return the value, never null
     */
    public UUID workstationId() {
        return Utils.required(workstationId, "workstation_id");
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
        RedTeamHandoffPromptResponse that = (RedTeamHandoffPromptResponse) o;
        return Objects.equals(findingId, that.findingId)
                && Objects.equals(prompt, that.prompt)
                && Objects.equals(runId, that.runId)
                && Objects.equals(workstationId, that.workstationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(findingId, prompt, runId, workstationId, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamHandoffPromptResponse{"
                + "findingId="
                + findingId
                + ", prompt="
                + prompt
                + ", runId="
                + runId
                + ", workstationId="
                + workstationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamHandoffPromptResponse}. */
    public static final class Builder {
        private UUID findingId;
        private String prompt;
        private UUID runId;
        private UUID workstationId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code finding_id} property.
         *
         * @param findingId the value
         * @return this builder
         */
        public Builder findingId(UUID findingId) {
            this.findingId = findingId;
            return this;
        }

        /**
         * The {@code prompt} property.
         *
         * @param prompt the value
         * @return this builder
         */
        public Builder prompt(String prompt) {
            this.prompt = prompt;
            return this;
        }

        /**
         * The {@code run_id} property.
         *
         * @param runId the value
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = runId;
            return this;
        }

        /**
         * The {@code workstation_id} property.
         *
         * @param workstationId the value
         * @return this builder
         */
        public Builder workstationId(UUID workstationId) {
            this.workstationId = workstationId;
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
         * The {@code RedTeamHandoffPromptResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamHandoffPromptResponse build() {
            Utils.checkRequired(findingId, "finding_id");
            Utils.checkRequired(prompt, "prompt");
            Utils.checkRequired(runId, "run_id");
            Utils.checkRequired(workstationId, "workstation_id");
            return new RedTeamHandoffPromptResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamHandoffPromptResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamHandoffPromptResponse fromJson(String json) {
        return Utils.parse(json, RedTeamHandoffPromptResponse.class);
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
