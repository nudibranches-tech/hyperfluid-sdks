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
 * Edit a Trino pipeline (Markitdown, HephaistosPdfeed, Labelizer, Omnifeed).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateTrinoPipelineRequest {
    @JsonProperty("classification")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ClassificationConfig> classification = JsonField.missing();

    @JsonProperty("decision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DecideStepConfig> decision = JsonField.missing();

    @JsonProperty("max_duration_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxDurationMinutes = JsonField.missing();

    @JsonProperty("metadata_storage")
    private MetadataStorageConfig metadataStorage;

    @JsonProperty("ocr_provider")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OcrProviderConfig> ocrProvider = JsonField.missing();

    @JsonProperty("pipeline_type")
    private PipelineType pipelineType;

    @JsonProperty("schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedule = JsonField.missing();

    @JsonProperty("source")
    private FileSorterSourceConfig source;

    @JsonProperty("split_by_page")
    private Boolean splitByPage;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateTrinoPipelineRequest() {}

    private UpdateTrinoPipelineRequest(Builder builder) {
        this.classification = builder.classification;
        this.decision = builder.decision;
        this.maxDurationMinutes = builder.maxDurationMinutes;
        this.metadataStorage = builder.metadataStorage;
        this.ocrProvider = builder.ocrProvider;
        this.pipelineType = builder.pipelineType;
        this.schedule = builder.schedule;
        this.source = builder.source;
        this.splitByPage = builder.splitByPage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateTrinoPipelineRequest}.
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
        builder.classification = classification;
        builder.decision = decision;
        builder.maxDurationMinutes = maxDurationMinutes;
        builder.metadataStorage = metadataStorage;
        builder.ocrProvider = ocrProvider;
        builder.pipelineType = pipelineType;
        builder.schedule = schedule;
        builder.source = source;
        builder.splitByPage = splitByPage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code classification} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ClassificationConfig> classification() {
        return classification.asOptional();
    }

    /**
     * The {@code decision} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DecideStepConfig> decision() {
        return decision.asOptional();
    }

    /**
     * Run budget in minutes; absent means "derive it from the schedule".
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxDurationMinutes() {
        return maxDurationMinutes.asOptional();
    }

    /**
     * The {@code metadata_storage} property.
     *
     * @return the value, never null
     */
    public MetadataStorageConfig metadataStorage() {
        return Utils.required(metadataStorage, "metadata_storage");
    }

    /**
     * The {@code ocr_provider} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OcrProviderConfig> ocrProvider() {
        return ocrProvider.asOptional();
    }

    /**
     * The {@code pipeline_type} property.
     *
     * @return the value, never null
     */
    public PipelineType pipelineType() {
        return Utils.required(pipelineType, "pipeline_type");
    }

    /**
     * New cron expression or <code>"one_off"</code>; omit to keep the schedule.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schedule() {
        return schedule.asOptional();
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public FileSorterSourceConfig source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code split_by_page} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> splitByPage() {
        return Optional.ofNullable(splitByPage);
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
        UpdateTrinoPipelineRequest that = (UpdateTrinoPipelineRequest) o;
        return Objects.equals(classification, that.classification)
                && Objects.equals(decision, that.decision)
                && Objects.equals(maxDurationMinutes, that.maxDurationMinutes)
                && Objects.equals(metadataStorage, that.metadataStorage)
                && Objects.equals(ocrProvider, that.ocrProvider)
                && Objects.equals(pipelineType, that.pipelineType)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(source, that.source)
                && Objects.equals(splitByPage, that.splitByPage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                classification,
                decision,
                maxDurationMinutes,
                metadataStorage,
                ocrProvider,
                pipelineType,
                schedule,
                source,
                splitByPage,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateTrinoPipelineRequest{"
                + "classification="
                + classification
                + ", decision="
                + decision
                + ", maxDurationMinutes="
                + maxDurationMinutes
                + ", metadataStorage="
                + metadataStorage
                + ", ocrProvider="
                + ocrProvider
                + ", pipelineType="
                + pipelineType
                + ", schedule="
                + schedule
                + ", source="
                + source
                + ", splitByPage="
                + splitByPage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateTrinoPipelineRequest}. */
    public static final class Builder {
        private JsonField<ClassificationConfig> classification = JsonField.missing();
        private JsonField<DecideStepConfig> decision = JsonField.missing();
        private JsonField<Integer> maxDurationMinutes = JsonField.missing();
        private MetadataStorageConfig metadataStorage;
        private JsonField<OcrProviderConfig> ocrProvider = JsonField.missing();
        private PipelineType pipelineType;
        private JsonField<String> schedule = JsonField.missing();
        private FileSorterSourceConfig source;
        private Boolean splitByPage;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code classification} property.
         *
         * @param classification the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder classification(ClassificationConfig classification) {
            this.classification = JsonField.ofNullable(classification);
            return this;
        }

        /**
         * The {@code decision} property.
         *
         * @param decision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decision(DecideStepConfig decision) {
            this.decision = JsonField.ofNullable(decision);
            return this;
        }

        /**
         * Run budget in minutes; absent means "derive it from the schedule".
         *
         * @param maxDurationMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxDurationMinutes(Integer maxDurationMinutes) {
            this.maxDurationMinutes = JsonField.ofNullable(maxDurationMinutes);
            return this;
        }

        /**
         * The {@code metadata_storage} property.
         *
         * @param metadataStorage the value
         * @return this builder
         */
        public Builder metadataStorage(MetadataStorageConfig metadataStorage) {
            this.metadataStorage = metadataStorage;
            return this;
        }

        /**
         * The {@code ocr_provider} property.
         *
         * @param ocrProvider the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ocrProvider(OcrProviderConfig ocrProvider) {
            this.ocrProvider = JsonField.ofNullable(ocrProvider);
            return this;
        }

        /**
         * The {@code pipeline_type} property.
         *
         * @param pipelineType the value
         * @return this builder
         */
        public Builder pipelineType(PipelineType pipelineType) {
            this.pipelineType = pipelineType;
            return this;
        }

        /**
         * New cron expression or <code>"one_off"</code>; omit to keep the schedule.
         *
         * @param schedule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = JsonField.ofNullable(schedule);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(FileSorterSourceConfig source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code split_by_page} property.
         *
         * @param splitByPage the value
         * @return this builder
         */
        public Builder splitByPage(Boolean splitByPage) {
            this.splitByPage = splitByPage;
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
         * The {@code UpdateTrinoPipelineRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateTrinoPipelineRequest build() {
            Utils.checkRequired(metadataStorage, "metadata_storage");
            Utils.checkRequired(pipelineType, "pipeline_type");
            Utils.checkRequired(source, "source");
            return new UpdateTrinoPipelineRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateTrinoPipelineRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateTrinoPipelineRequest fromJson(String json) {
        return Utils.parse(json, UpdateTrinoPipelineRequest.class);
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
