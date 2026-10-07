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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiEditRequest {
    @JsonProperty("context")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> context = JsonField.missing();

    @JsonProperty("instruction")
    private String instruction;

    @JsonProperty("language")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> language = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("provider")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> provider = JsonField.missing();

    @JsonProperty("selection")
    private String selection;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiEditRequest() {}

    private AiEditRequest(Builder builder) {
        this.context = builder.context;
        this.instruction = builder.instruction;
        this.language = builder.language;
        this.model = builder.model;
        this.provider = builder.provider;
        this.selection = builder.selection;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiEditRequest}.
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
        builder.context = context;
        builder.instruction = instruction;
        builder.language = language;
        builder.model = model;
        builder.provider = provider;
        builder.selection = selection;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Optional surrounding code (rest of the file / function) for context. Sent for reference only
     * — the model must not echo it back.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> context() {
        return context.asOptional();
    }

    /**
     * Natural-language instruction, e.g. "add error handling", "make it async".
     *
     * @return the value, never null
     */
    public String instruction() {
        return Utils.required(instruction, "instruction");
    }

    /**
     * Language id for the prompt (e.g. "typescript", "rust"). Best-effort hint.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> language() {
        return language.asOptional();
    }

    /**
     * Override the model id for this edit (paired with <code>provider</code>). Falls back to the
     * workstation's configured model when unset.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * Override the inference PROVIDER for THIS edit ("sapience" | "openrouter"), so the IDE can
     * pick the inline-edit model independently of the agent (the per-VM inline selector). Falls
     * back to the workstation's configured provider when unset. The key is still resolved
     * server-side from the workstation's own secrets, so the override can't exfiltrate anything.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> provider() {
        return provider.asOptional();
    }

    /**
     * The code the user selected to rewrite.
     *
     * @return the value, never null
     */
    public String selection() {
        return Utils.required(selection, "selection");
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
        AiEditRequest that = (AiEditRequest) o;
        return Objects.equals(context, that.context)
                && Objects.equals(instruction, that.instruction)
                && Objects.equals(language, that.language)
                && Objects.equals(model, that.model)
                && Objects.equals(provider, that.provider)
                && Objects.equals(selection, that.selection)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                context, instruction, language, model, provider, selection, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiEditRequest{"
                + "context="
                + context
                + ", instruction="
                + instruction
                + ", language="
                + language
                + ", model="
                + model
                + ", provider="
                + provider
                + ", selection="
                + selection
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiEditRequest}. */
    public static final class Builder {
        private JsonField<String> context = JsonField.missing();
        private String instruction;
        private JsonField<String> language = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<String> provider = JsonField.missing();
        private String selection;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Optional surrounding code (rest of the file / function) for context. Sent for reference
         * only — the model must not echo it back.
         *
         * @param context the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder context(String context) {
            this.context = JsonField.ofNullable(context);
            return this;
        }

        /**
         * Natural-language instruction, e.g. "add error handling", "make it async".
         *
         * @param instruction the value
         * @return this builder
         */
        public Builder instruction(String instruction) {
            this.instruction = instruction;
            return this;
        }

        /**
         * Language id for the prompt (e.g. "typescript", "rust"). Best-effort hint.
         *
         * @param language the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder language(String language) {
            this.language = JsonField.ofNullable(language);
            return this;
        }

        /**
         * Override the model id for this edit (paired with <code>provider</code>). Falls back to
         * the workstation's configured model when unset.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * Override the inference PROVIDER for THIS edit ("sapience" | "openrouter"), so the IDE can
         * pick the inline-edit model independently of the agent (the per-VM inline selector). Falls
         * back to the workstation's configured provider when unset. The key is still resolved
         * server-side from the workstation's own secrets, so the override can't exfiltrate
         * anything.
         *
         * @param provider the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder provider(String provider) {
            this.provider = JsonField.ofNullable(provider);
            return this;
        }

        /**
         * The code the user selected to rewrite.
         *
         * @param selection the value
         * @return this builder
         */
        public Builder selection(String selection) {
            this.selection = selection;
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
         * The {@code AiEditRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiEditRequest build() {
            Utils.checkRequired(instruction, "instruction");
            Utils.checkRequired(selection, "selection");
            return new AiEditRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiEditRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiEditRequest fromJson(String json) {
        return Utils.parse(json, AiEditRequest.class);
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
