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
 * The preset of a catalog, its AI model, its run limits, whether its Builder splits work across
 * parallel agents, and the forge organization that holds its repositories. The catalog's harbor is
 * the one whose forge and registry it uses (ADR-0060 D12): it is the route's, never a setting.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CatalogSettings {
    @JsonProperty("forge_org")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> forgeOrg = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiModel> model = JsonField.missing();

    @JsonProperty("parallel_workers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> parallelWorkers = JsonField.missing();

    @JsonProperty("preset")
    private Preset preset;

    @JsonProperty("run_limits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunLimits> runLimits = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CatalogSettings() {}

    private CatalogSettings(Builder builder) {
        this.forgeOrg = builder.forgeOrg;
        this.model = builder.model;
        this.parallelWorkers = builder.parallelWorkers;
        this.preset = builder.preset;
        this.runLimits = builder.runLimits;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CatalogSettings}.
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
        builder.forgeOrg = forgeOrg;
        builder.model = model;
        builder.parallelWorkers = parallelWorkers;
        builder.preset = preset;
        builder.runLimits = runLimits;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The organization on the forge that holds its repositories.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> forgeOrg() {
        return forgeOrg.asOptional();
    }

    /**
     * The {@code model} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiModel> model() {
        return model.asOptional();
    }

    /**
     * Whether the Builder may split its work across parallel worker sub-agents. Absent until the
     * catalog sets it, which is off: a model served one request at a time only queues them. Stored
     * as NULL when unset and resolved ([<code>CatalogSettings::parallel_workers</code>]) when a run
     * starts.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> parallelWorkers() {
        return parallelWorkers.asOptional();
    }

    /**
     * The {@code preset} property.
     *
     * @return the value, never null
     */
    public Preset preset() {
        return Utils.required(preset, "preset");
    }

    /**
     * The {@code run_limits} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunLimits> runLimits() {
        return runLimits.asOptional();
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
        CatalogSettings that = (CatalogSettings) o;
        return Objects.equals(forgeOrg, that.forgeOrg)
                && Objects.equals(model, that.model)
                && Objects.equals(parallelWorkers, that.parallelWorkers)
                && Objects.equals(preset, that.preset)
                && Objects.equals(runLimits, that.runLimits)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                forgeOrg, model, parallelWorkers, preset, runLimits, additionalProperties);
    }

    @Override
    public String toString() {
        return "CatalogSettings{"
                + "forgeOrg="
                + forgeOrg
                + ", model="
                + model
                + ", parallelWorkers="
                + parallelWorkers
                + ", preset="
                + preset
                + ", runLimits="
                + runLimits
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CatalogSettings}. */
    public static final class Builder {
        private JsonField<String> forgeOrg = JsonField.missing();
        private JsonField<AiModel> model = JsonField.missing();
        private JsonField<Boolean> parallelWorkers = JsonField.missing();
        private Preset preset;
        private JsonField<RunLimits> runLimits = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The organization on the forge that holds its repositories.
         *
         * @param forgeOrg the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder forgeOrg(String forgeOrg) {
            this.forgeOrg = JsonField.ofNullable(forgeOrg);
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(AiModel model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * Whether the Builder may split its work across parallel worker sub-agents. Absent until
         * the catalog sets it, which is off: a model served one request at a time only queues them.
         * Stored as NULL when unset and resolved ([<code>CatalogSettings::parallel_workers</code>])
         * when a run starts.
         *
         * @param parallelWorkers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parallelWorkers(Boolean parallelWorkers) {
            this.parallelWorkers = JsonField.ofNullable(parallelWorkers);
            return this;
        }

        /**
         * The {@code preset} property.
         *
         * @param preset the value
         * @return this builder
         */
        public Builder preset(Preset preset) {
            this.preset = preset;
            return this;
        }

        /**
         * The {@code run_limits} property.
         *
         * @param runLimits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runLimits(RunLimits runLimits) {
            this.runLimits = JsonField.ofNullable(runLimits);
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
         * The {@code CatalogSettings}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CatalogSettings build() {
            Utils.checkRequired(preset, "preset");
            return new CatalogSettings(this);
        }
    }

    /**
     * Parse {@code json} as {@code CatalogSettings}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CatalogSettings fromJson(String json) {
        return Utils.parse(json, CatalogSettings.class);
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
