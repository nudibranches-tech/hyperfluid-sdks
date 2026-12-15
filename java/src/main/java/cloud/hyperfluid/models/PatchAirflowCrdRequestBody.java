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
public final class PatchAirflowCrdRequestBody {
    @JsonProperty("config")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, String>> config = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AirflowEgressRequest> egress = JsonField.missing();

    @JsonProperty("egress_generation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> egressGeneration = JsonField.missing();

    @JsonProperty("node_tier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AirflowNodeTier> nodeTier = JsonField.missing();

    @JsonProperty("runtime_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runtimeImage = JsonField.missing();

    @JsonProperty("sleep_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> sleepMode = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tags = JsonField.missing();

    @JsonProperty("task_quota_max_pods")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> taskQuotaMaxPods = JsonField.missing();

    @JsonProperty("triggerer_enabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> triggererEnabled = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchAirflowCrdRequestBody() {}

    private PatchAirflowCrdRequestBody(Builder builder) {
        this.config = builder.config.map(Utils::copyMap);
        this.description = builder.description;
        this.egress = builder.egress;
        this.egressGeneration = builder.egressGeneration;
        this.nodeTier = builder.nodeTier;
        this.runtimeImage = builder.runtimeImage;
        this.sleepMode = builder.sleepMode;
        this.tags = builder.tags.map(Utils::copyList);
        this.taskQuotaMaxPods = builder.taskQuotaMaxPods;
        this.triggererEnabled = builder.triggererEnabled;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchAirflowCrdRequestBody}.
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
        builder.config = config.map(Utils::mutableMap);
        builder.description = description;
        builder.egress = egress;
        builder.egressGeneration = egressGeneration;
        builder.nodeTier = nodeTier;
        builder.runtimeImage = runtimeImage;
        builder.sleepMode = sleepMode;
        builder.tags = tags.map(Utils::mutableList);
        builder.taskQuotaMaxPods = taskQuotaMaxPods;
        builder.triggererEnabled = triggererEnabled;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Replace the <code>airflow.cfg</code> overrides. Omitted = unchanged; an empty map clears
     * them. Platform-owned keys are refused with a 400 listing them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, String>> config() {
        return config.asOptional();
    }

    /**
     * Optional description (DB-only, not stored in the CRD).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AirflowEgressRequest> egress() {
        return egress.asOptional();
    }

    /**
     * The <code>generation</code> of the <code>GET .../crd</code> the egress form was filled from.
     * With <code>egress</code>, the <code>PATCH</code> is refused with <code>409</code> (<code>
     * fields:
     * ["AIRFLOW_EGRESS_CHANGED"]</code>) when the environment's spec changed since, so a stale form
     * never re-adds what someone else just removed. Ignored without <code>egress</code>; omitted =
     * no check.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> egressGeneration() {
        return egressGeneration.asOptional();
    }

    /**
     * The {@code node_tier} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AirflowNodeTier> nodeTier() {
        return nodeTier.asOptional();
    }

    /**
     * Override the platform Airflow runtime image. Omitted = unchanged; <code>null</code> (or an
     * empty string) clears the pin back to the platform default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runtimeImage() {
        return runtimeImage.asOptional();
    }

    /**
     * Sleep mode: scale all components to 0.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> sleepMode() {
        return sleepMode.asOptional();
    }

    /**
     * User-defined tags (DB-only, not stored in the CRD).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tags() {
        return tags.asOptional();
    }

    /**
     * Replace the task namespace's <code>count/pods</code> ceiling. Omitted = unchanged; <code>0
     * </code> clears it back to the platform default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> taskQuotaMaxPods() {
        return taskQuotaMaxPods.asOptional();
    }

    /**
     * Deferrable-operator (triggerer) support.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> triggererEnabled() {
        return triggererEnabled.asOptional();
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
        PatchAirflowCrdRequestBody that = (PatchAirflowCrdRequestBody) o;
        return Objects.equals(config, that.config)
                && Objects.equals(description, that.description)
                && Objects.equals(egress, that.egress)
                && Objects.equals(egressGeneration, that.egressGeneration)
                && Objects.equals(nodeTier, that.nodeTier)
                && Objects.equals(runtimeImage, that.runtimeImage)
                && Objects.equals(sleepMode, that.sleepMode)
                && Objects.equals(tags, that.tags)
                && Objects.equals(taskQuotaMaxPods, that.taskQuotaMaxPods)
                && Objects.equals(triggererEnabled, that.triggererEnabled)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                config,
                description,
                egress,
                egressGeneration,
                nodeTier,
                runtimeImage,
                sleepMode,
                tags,
                taskQuotaMaxPods,
                triggererEnabled,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchAirflowCrdRequestBody{"
                + "config="
                + config
                + ", description="
                + description
                + ", egress="
                + egress
                + ", egressGeneration="
                + egressGeneration
                + ", nodeTier="
                + nodeTier
                + ", runtimeImage="
                + runtimeImage
                + ", sleepMode="
                + sleepMode
                + ", tags="
                + tags
                + ", taskQuotaMaxPods="
                + taskQuotaMaxPods
                + ", triggererEnabled="
                + triggererEnabled
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchAirflowCrdRequestBody}. */
    public static final class Builder {
        private JsonField<Map<String, String>> config = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<AirflowEgressRequest> egress = JsonField.missing();
        private JsonField<Long> egressGeneration = JsonField.missing();
        private JsonField<AirflowNodeTier> nodeTier = JsonField.missing();
        private JsonField<String> runtimeImage = JsonField.missing();
        private JsonField<Boolean> sleepMode = JsonField.missing();
        private JsonField<List<String>> tags = JsonField.missing();
        private JsonField<Integer> taskQuotaMaxPods = JsonField.missing();
        private JsonField<Boolean> triggererEnabled = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Replace the <code>airflow.cfg</code> overrides. Omitted = unchanged; an empty map clears
         * them. Platform-owned keys are refused with a 400 listing them.
         *
         * @param config the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder config(Map<String, String> config) {
            this.config = JsonField.ofNullable(Utils.mutableMap(config));
            return this;
        }

        /**
         * Puts an entry in {@code config}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putConfigItem(String key, String item) {
            Map<String, String> items = this.config.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.config = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * Optional description (DB-only, not stored in the CRD).
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(AirflowEgressRequest egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The <code>generation</code> of the <code>GET .../crd</code> the egress form was filled
         * from. With <code>egress</code>, the <code>PATCH</code> is refused with <code>409</code> (
         * <code>fields:
         * ["AIRFLOW_EGRESS_CHANGED"]</code>) when the environment's spec changed since, so a stale
         * form never re-adds what someone else just removed. Ignored without <code>egress</code>;
         * omitted = no check.
         *
         * @param egressGeneration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egressGeneration(Long egressGeneration) {
            this.egressGeneration = JsonField.ofNullable(egressGeneration);
            return this;
        }

        /**
         * The {@code node_tier} property.
         *
         * @param nodeTier the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nodeTier(AirflowNodeTier nodeTier) {
            this.nodeTier = JsonField.ofNullable(nodeTier);
            return this;
        }

        /**
         * Override the platform Airflow runtime image. Omitted = unchanged; <code>null</code> (or
         * an empty string) clears the pin back to the platform default.
         *
         * @param runtimeImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runtimeImage(String runtimeImage) {
            this.runtimeImage = JsonField.ofNullable(runtimeImage);
            return this;
        }

        /**
         * Sleep mode: scale all components to 0.
         *
         * @param sleepMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sleepMode(Boolean sleepMode) {
            this.sleepMode = JsonField.ofNullable(sleepMode);
            return this;
        }

        /**
         * User-defined tags (DB-only, not stored in the CRD).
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
         * Replace the task namespace's <code>count/pods</code> ceiling. Omitted = unchanged; <code>
         * 0</code> clears it back to the platform default.
         *
         * @param taskQuotaMaxPods the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder taskQuotaMaxPods(Integer taskQuotaMaxPods) {
            this.taskQuotaMaxPods = JsonField.ofNullable(taskQuotaMaxPods);
            return this;
        }

        /**
         * Deferrable-operator (triggerer) support.
         *
         * @param triggererEnabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder triggererEnabled(Boolean triggererEnabled) {
            this.triggererEnabled = JsonField.ofNullable(triggererEnabled);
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
         * The {@code PatchAirflowCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchAirflowCrdRequestBody build() {
            return new PatchAirflowCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchAirflowCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchAirflowCrdRequestBody fromJson(String json) {
        return Utils.parse(json, PatchAirflowCrdRequestBody.class);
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
