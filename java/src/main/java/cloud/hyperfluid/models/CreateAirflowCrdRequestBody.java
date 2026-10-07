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
public final class CreateAirflowCrdRequestBody {
    @JsonProperty("config")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, String>> config = JsonField.missing();

    @JsonProperty("dag_bucket_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> dagBucketRef = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AirflowEgressRequest> egress = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("node_tier")
    private AirflowNodeTier nodeTier;

    @JsonProperty("postgres_ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> postgresRef = JsonField.missing();

    @JsonProperty("runtime_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runtimeImage = JsonField.missing();

    @JsonProperty("sleep_mode")
    private Boolean sleepMode;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("task_quota_max_pods")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> taskQuotaMaxPods = JsonField.missing();

    @JsonProperty("triggerer_enabled")
    private Boolean triggererEnabled;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateAirflowCrdRequestBody() {}

    private CreateAirflowCrdRequestBody(Builder builder) {
        this.config = builder.config.map(Utils::copyMap);
        this.dagBucketRef = builder.dagBucketRef;
        this.description = builder.description;
        this.egress = builder.egress;
        this.name = builder.name;
        this.nodeTier = builder.nodeTier;
        this.postgresRef = builder.postgresRef;
        this.runtimeImage = builder.runtimeImage;
        this.sleepMode = builder.sleepMode;
        this.tags = Utils.copyList(builder.tags);
        this.taskQuotaMaxPods = builder.taskQuotaMaxPods;
        this.triggererEnabled = builder.triggererEnabled;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateAirflowCrdRequestBody}.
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
        builder.dagBucketRef = dagBucketRef;
        builder.description = description;
        builder.egress = egress;
        builder.name = name;
        builder.nodeTier = nodeTier;
        builder.postgresRef = postgresRef;
        builder.runtimeImage = runtimeImage;
        builder.sleepMode = sleepMode;
        builder.tags = Utils.mutableList(tags);
        builder.taskQuotaMaxPods = taskQuotaMaxPods;
        builder.triggererEnabled = triggererEnabled;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>airflow.cfg</code> overrides as <code>section.key</code> → value (rendered as <code>
     * AIRFLOW__SECTION__KEY</code>). Platform-owned keys — executor, auth, execution API, database,
     * remote logging, secrets backend — are refused with a 400 listing them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, String>> config() {
        return config.asOptional();
    }

    /**
     * Name of an existing bucket (in the Harbor namespace) to use for DAG delivery. When omitted,
     * the operator provisions a dedicated HFBucket <code>{name}-airflow</code> (ADR-0021 §1).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> dagBucketRef() {
        return dagBucketRef.asOptional();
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
     * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a
     * hyphen.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code node_tier} property.
     *
     * @return the value, empty when unset
     */
    public Optional<AirflowNodeTier> nodeTier() {
        return Optional.ofNullable(nodeTier);
    }

    /**
     * Name of an existing <code>ManagedPostgreSQL</code> (in the Harbor namespace) to host
     * Airflow's metadata DB. When omitted, the operator provisions a dedicated <code>
     * ManagedPostgreSQL</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> postgresRef() {
        return postgresRef.asOptional();
    }

    /**
     * Override the platform Airflow runtime image. When omitted, the operator-default image is
     * used.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runtimeImage() {
        return runtimeImage.asOptional();
    }

    /**
     * Sleep mode: scale all components to 0 (schedules stop firing).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> sleepMode() {
        return Optional.ofNullable(sleepMode);
    }

    /**
     * User-defined tags (DB-only, not stored in the CRD).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
    }

    /**
     * <code>count/pods</code> ceiling for the environment's task namespace. Omitted or <code>0
     * </code> leaves the platform default in charge (nothing is persisted).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> taskQuotaMaxPods() {
        return taskQuotaMaxPods.asOptional();
    }

    /**
     * Deferrable-operator (triggerer) support. Defaults to enabled (ADR-0019 §2).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> triggererEnabled() {
        return Optional.ofNullable(triggererEnabled);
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
        CreateAirflowCrdRequestBody that = (CreateAirflowCrdRequestBody) o;
        return Objects.equals(config, that.config)
                && Objects.equals(dagBucketRef, that.dagBucketRef)
                && Objects.equals(description, that.description)
                && Objects.equals(egress, that.egress)
                && Objects.equals(name, that.name)
                && Objects.equals(nodeTier, that.nodeTier)
                && Objects.equals(postgresRef, that.postgresRef)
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
                dagBucketRef,
                description,
                egress,
                name,
                nodeTier,
                postgresRef,
                runtimeImage,
                sleepMode,
                tags,
                taskQuotaMaxPods,
                triggererEnabled,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateAirflowCrdRequestBody{"
                + "config="
                + config
                + ", dagBucketRef="
                + dagBucketRef
                + ", description="
                + description
                + ", egress="
                + egress
                + ", name="
                + name
                + ", nodeTier="
                + nodeTier
                + ", postgresRef="
                + postgresRef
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

    /** Builds {@link CreateAirflowCrdRequestBody}. */
    public static final class Builder {
        private JsonField<Map<String, String>> config = JsonField.missing();
        private JsonField<String> dagBucketRef = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<AirflowEgressRequest> egress = JsonField.missing();
        private String name;
        private AirflowNodeTier nodeTier;
        private JsonField<String> postgresRef = JsonField.missing();
        private JsonField<String> runtimeImage = JsonField.missing();
        private Boolean sleepMode;
        private List<String> tags;
        private JsonField<Integer> taskQuotaMaxPods = JsonField.missing();
        private Boolean triggererEnabled;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>airflow.cfg</code> overrides as <code>section.key</code> → value (rendered as
         * <code>AIRFLOW__SECTION__KEY</code>). Platform-owned keys — executor, auth, execution API,
         * database, remote logging, secrets backend — are refused with a 400 listing them.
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
         * Name of an existing bucket (in the Harbor namespace) to use for DAG delivery. When
         * omitted, the operator provisions a dedicated HFBucket <code>{name}-airflow</code>
         * (ADR-0021 §1).
         *
         * @param dagBucketRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dagBucketRef(String dagBucketRef) {
            this.dagBucketRef = JsonField.ofNullable(dagBucketRef);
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
         * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end
         * with a hyphen.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code node_tier} property.
         *
         * @param nodeTier the value
         * @return this builder
         */
        public Builder nodeTier(AirflowNodeTier nodeTier) {
            this.nodeTier = nodeTier;
            return this;
        }

        /**
         * Name of an existing <code>ManagedPostgreSQL</code> (in the Harbor namespace) to host
         * Airflow's metadata DB. When omitted, the operator provisions a dedicated <code>
         * ManagedPostgreSQL</code>.
         *
         * @param postgresRef the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder postgresRef(String postgresRef) {
            this.postgresRef = JsonField.ofNullable(postgresRef);
            return this;
        }

        /**
         * Override the platform Airflow runtime image. When omitted, the operator-default image is
         * used.
         *
         * @param runtimeImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runtimeImage(String runtimeImage) {
            this.runtimeImage = JsonField.ofNullable(runtimeImage);
            return this;
        }

        /**
         * Sleep mode: scale all components to 0 (schedules stop firing).
         *
         * @param sleepMode the value
         * @return this builder
         */
        public Builder sleepMode(Boolean sleepMode) {
            this.sleepMode = sleepMode;
            return this;
        }

        /**
         * User-defined tags (DB-only, not stored in the CRD).
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
            return this;
        }

        /**
         * <code>count/pods</code> ceiling for the environment's task namespace. Omitted or <code>0
         * </code> leaves the platform default in charge (nothing is persisted).
         *
         * @param taskQuotaMaxPods the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder taskQuotaMaxPods(Integer taskQuotaMaxPods) {
            this.taskQuotaMaxPods = JsonField.ofNullable(taskQuotaMaxPods);
            return this;
        }

        /**
         * Deferrable-operator (triggerer) support. Defaults to enabled (ADR-0019 §2).
         *
         * @param triggererEnabled the value
         * @return this builder
         */
        public Builder triggererEnabled(Boolean triggererEnabled) {
            this.triggererEnabled = triggererEnabled;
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
         * The {@code CreateAirflowCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateAirflowCrdRequestBody build() {
            Utils.checkRequired(name, "name");
            return new CreateAirflowCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateAirflowCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateAirflowCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateAirflowCrdRequestBody.class);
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
