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
 * A model the user can run a turn on. <code>id</code> is the "providerID/modelID" string the
 * message POST forwards to opencode. The list is opencode's OWN view (<code>GET /config/providers
 * </code>) filtered to the workstation's configured inference provider, so every entry is by
 * construction a model opencode can resolve — the entrypoint registers the provider's full
 * catalogue in opencode's config (<code>dev-workstations/image/entrypoint.sh</code>, <code>
 * configure_opencode_provider</code>).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ModelOption {
    @JsonProperty("attachment")
    private Boolean attachment;

    @JsonProperty("context")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> context = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("is_default")
    private Boolean isDefault;

    @JsonProperty("label")
    private String label;

    @JsonProperty("provider")
    private String provider;

    @JsonProperty("provider_name")
    private String providerName;

    @JsonProperty("reasoning")
    private Boolean reasoning;

    @JsonProperty("tool_call")
    private Boolean toolCall;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ModelOption() {}

    private ModelOption(Builder builder) {
        this.attachment = builder.attachment;
        this.context = builder.context;
        this.id = builder.id;
        this.isDefault = builder.isDefault;
        this.label = builder.label;
        this.provider = builder.provider;
        this.providerName = builder.providerName;
        this.reasoning = builder.reasoning;
        this.toolCall = builder.toolCall;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ModelOption}.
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
        builder.attachment = attachment;
        builder.context = context;
        builder.id = id;
        builder.isDefault = isDefault;
        builder.label = label;
        builder.provider = provider;
        builder.providerName = providerName;
        builder.reasoning = reasoning;
        builder.toolCall = toolCall;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The model accepts image input (attachments are handed to it).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> attachment() {
        return Optional.ofNullable(attachment);
    }

    /**
     * Context window length, when the provider reports it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> context() {
        return context.asOptional();
    }

    /**
     * "providerID/modelID", e.g. "openrouter/&lt;provider&gt;/&lt;model&gt;".
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * True for the model opencode falls back to when a turn sends no explicit <code>model</code>:
     * opencode's configured <code>model</code> (which the entrypoint sets from the workstation's
     * <code>inference.model</code>, else its curated default). Read live from this workstation's
     * opencode, so it is always this workstation's default. The picker uses it to name + pre-select
     * the default instead of a generic "Auto" entry.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> isDefault() {
        return Optional.ofNullable(isDefault);
    }

    /**
     * Human label, e.g. "Anthropic: Claude 3.5 Sonnet".
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * opencode provider id: "sapience" (in-cluster / local) or "openrouter" (remote). The picker
     * groups on it.
     *
     * @return the value, never null
     */
    public String provider() {
        return Utils.required(provider, "provider");
    }

    /**
     * Provider display name as opencode reports it ("OpenRouter", "Sapience (in-cluster)"), for the
     * picker's group heading.
     *
     * @return the value, empty when unset
     */
    public Optional<String> providerName() {
        return Optional.ofNullable(providerName);
    }

    /**
     * The model emits a reasoning trace.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> reasoning() {
        return Optional.ofNullable(reasoning);
    }

    /**
     * The model can call tools — an agentic turn needs this.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> toolCall() {
        return Optional.ofNullable(toolCall);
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
        ModelOption that = (ModelOption) o;
        return Objects.equals(attachment, that.attachment)
                && Objects.equals(context, that.context)
                && Objects.equals(id, that.id)
                && Objects.equals(isDefault, that.isDefault)
                && Objects.equals(label, that.label)
                && Objects.equals(provider, that.provider)
                && Objects.equals(providerName, that.providerName)
                && Objects.equals(reasoning, that.reasoning)
                && Objects.equals(toolCall, that.toolCall)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attachment,
                context,
                id,
                isDefault,
                label,
                provider,
                providerName,
                reasoning,
                toolCall,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ModelOption{"
                + "attachment="
                + attachment
                + ", context="
                + context
                + ", id="
                + id
                + ", isDefault="
                + isDefault
                + ", label="
                + label
                + ", provider="
                + provider
                + ", providerName="
                + providerName
                + ", reasoning="
                + reasoning
                + ", toolCall="
                + toolCall
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ModelOption}. */
    public static final class Builder {
        private Boolean attachment;
        private JsonField<Long> context = JsonField.missing();
        private String id;
        private Boolean isDefault;
        private String label;
        private String provider;
        private String providerName;
        private Boolean reasoning;
        private Boolean toolCall;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The model accepts image input (attachments are handed to it).
         *
         * @param attachment the value
         * @return this builder
         */
        public Builder attachment(Boolean attachment) {
            this.attachment = attachment;
            return this;
        }

        /**
         * Context window length, when the provider reports it.
         *
         * @param context the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder context(Long context) {
            this.context = JsonField.ofNullable(context);
            return this;
        }

        /**
         * "providerID/modelID", e.g. "openrouter/&lt;provider&gt;/&lt;model&gt;".
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * True for the model opencode falls back to when a turn sends no explicit <code>model
         * </code>: opencode's configured <code>model</code> (which the entrypoint sets from the
         * workstation's <code>inference.model</code>, else its curated default). Read live from
         * this workstation's opencode, so it is always this workstation's default. The picker uses
         * it to name + pre-select the default instead of a generic "Auto" entry.
         *
         * @param isDefault the value
         * @return this builder
         */
        public Builder isDefault(Boolean isDefault) {
            this.isDefault = isDefault;
            return this;
        }

        /**
         * Human label, e.g. "Anthropic: Claude 3.5 Sonnet".
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * opencode provider id: "sapience" (in-cluster / local) or "openrouter" (remote). The
         * picker groups on it.
         *
         * @param provider the value
         * @return this builder
         */
        public Builder provider(String provider) {
            this.provider = provider;
            return this;
        }

        /**
         * Provider display name as opencode reports it ("OpenRouter", "Sapience (in-cluster)"), for
         * the picker's group heading.
         *
         * @param providerName the value
         * @return this builder
         */
        public Builder providerName(String providerName) {
            this.providerName = providerName;
            return this;
        }

        /**
         * The model emits a reasoning trace.
         *
         * @param reasoning the value
         * @return this builder
         */
        public Builder reasoning(Boolean reasoning) {
            this.reasoning = reasoning;
            return this;
        }

        /**
         * The model can call tools — an agentic turn needs this.
         *
         * @param toolCall the value
         * @return this builder
         */
        public Builder toolCall(Boolean toolCall) {
            this.toolCall = toolCall;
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
         * The {@code ModelOption}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ModelOption build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(label, "label");
            Utils.checkRequired(provider, "provider");
            return new ModelOption(this);
        }
    }

    /**
     * Parse {@code json} as {@code ModelOption}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ModelOption fromJson(String json) {
        return Utils.parse(json, ModelOption.class);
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
