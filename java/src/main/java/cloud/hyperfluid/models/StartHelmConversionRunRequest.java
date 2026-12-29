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
import java.util.UUID;

/**
 * <code>POST /runs</code>. <code>model</code> is not on it: the environment's settings choose it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StartHelmConversionRunRequest {
    @JsonProperty("chart_path")
    private String chartPath;

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("engine")
    private HelmConversionEngine engine;

    @JsonProperty("ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ref = JsonField.missing();

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("values_file")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> valuesFile = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StartHelmConversionRunRequest() {}

    private StartHelmConversionRunRequest(Builder builder) {
        this.chartPath = builder.chartPath;
        this.egress = builder.egress;
        this.engine = builder.engine;
        this.ref = builder.ref;
        this.repositoryId = builder.repositoryId;
        this.valuesFile = builder.valuesFile;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StartHelmConversionRunRequest}.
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
        builder.chartPath = chartPath;
        builder.egress = egress;
        builder.engine = engine;
        builder.ref = ref;
        builder.repositoryId = repositoryId;
        builder.valuesFile = valuesFile;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The chart's directory, repository-relative; <code>.</code> is the root.
     *
     * @return the value, never null
     */
    public String chartPath() {
        return Utils.required(chartPath, "chart_path");
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * The {@code engine} property.
     *
     * @return the value, never null
     */
    public HelmConversionEngine engine() {
        return Utils.required(engine, "engine");
    }

    /**
     * What is converted, never what is pushed. Absent: the repository's default ref.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ref() {
        return ref.asOptional();
    }

    /**
     * The {@code repository_id} property.
     *
     * @return the value, never null
     */
    public UUID repositoryId() {
        return Utils.required(repositoryId, "repository_id");
    }

    /**
     * A values file, relative to the repository root.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> valuesFile() {
        return valuesFile.asOptional();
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
        StartHelmConversionRunRequest that = (StartHelmConversionRunRequest) o;
        return Objects.equals(chartPath, that.chartPath)
                && Objects.equals(egress, that.egress)
                && Objects.equals(engine, that.engine)
                && Objects.equals(ref, that.ref)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(valuesFile, that.valuesFile)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                chartPath, egress, engine, ref, repositoryId, valuesFile, additionalProperties);
    }

    @Override
    public String toString() {
        return "StartHelmConversionRunRequest{"
                + "chartPath="
                + chartPath
                + ", egress="
                + egress
                + ", engine="
                + engine
                + ", ref="
                + ref
                + ", repositoryId="
                + repositoryId
                + ", valuesFile="
                + valuesFile
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StartHelmConversionRunRequest}. */
    public static final class Builder {
        private String chartPath;
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private HelmConversionEngine engine;
        private JsonField<String> ref = JsonField.missing();
        private UUID repositoryId;
        private JsonField<String> valuesFile = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The chart's directory, repository-relative; <code>.</code> is the root.
         *
         * @param chartPath the value
         * @return this builder
         */
        public Builder chartPath(String chartPath) {
            this.chartPath = chartPath;
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The {@code engine} property.
         *
         * @param engine the value
         * @return this builder
         */
        public Builder engine(HelmConversionEngine engine) {
            this.engine = engine;
            return this;
        }

        /**
         * What is converted, never what is pushed. Absent: the repository's default ref.
         *
         * @param ref the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ref(String ref) {
            this.ref = JsonField.ofNullable(ref);
            return this;
        }

        /**
         * The {@code repository_id} property.
         *
         * @param repositoryId the value
         * @return this builder
         */
        public Builder repositoryId(UUID repositoryId) {
            this.repositoryId = repositoryId;
            return this;
        }

        /**
         * A values file, relative to the repository root.
         *
         * @param valuesFile the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder valuesFile(String valuesFile) {
            this.valuesFile = JsonField.ofNullable(valuesFile);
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
         * The {@code StartHelmConversionRunRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StartHelmConversionRunRequest build() {
            Utils.checkRequired(chartPath, "chart_path");
            Utils.checkRequired(engine, "engine");
            Utils.checkRequired(repositoryId, "repository_id");
            return new StartHelmConversionRunRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code StartHelmConversionRunRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StartHelmConversionRunRequest fromJson(String json) {
        return Utils.parse(json, StartHelmConversionRunRequest.class);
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
