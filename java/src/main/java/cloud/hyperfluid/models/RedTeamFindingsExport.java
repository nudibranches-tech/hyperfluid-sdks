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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * <code>GET …/export/findings</code>: every stored record of the run, the three verdicts included,
 * with the identity each tracked one is linked to.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamFindingsExport {
    @JsonProperty("findings")
    private List<RedTeamFindingResponse> findings;

    @JsonProperty("format")
    private String format;

    @JsonProperty("method")
    private String method;

    @JsonProperty("run")
    private RedTeamExportedRun run;

    @JsonProperty("version")
    private Integer version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamFindingsExport() {}

    private RedTeamFindingsExport(Builder builder) {
        this.findings = Utils.copyList(builder.findings);
        this.format = builder.format;
        this.method = builder.method;
        this.run = builder.run;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamFindingsExport}.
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
        builder.findings = Utils.mutableList(findings);
        builder.format = format;
        builder.method = method;
        builder.run = run;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code findings} property.
     *
     * @return the value, never null
     */
    public List<RedTeamFindingResponse> findings() {
        return Utils.required(findings, "findings");
    }

    /**
     * Always <code>hyperfluid.red_team.findings</code>.
     *
     * @return the value, never null
     */
    public String format() {
        return Utils.required(format, "format");
    }

    /**
     * The method (ADR-0066 Licence): the skill, its licence and commit.
     *
     * @return the value, never null
     */
    public String method() {
        return Utils.required(method, "method");
    }

    /**
     * The {@code run} property.
     *
     * @return the value, never null
     */
    public RedTeamExportedRun run() {
        return Utils.required(run, "run");
    }

    /**
     * The version of this format: 1.
     *
     * @return the value, never null
     */
    public Integer version() {
        return Utils.required(version, "version");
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
        RedTeamFindingsExport that = (RedTeamFindingsExport) o;
        return Objects.equals(findings, that.findings)
                && Objects.equals(format, that.format)
                && Objects.equals(method, that.method)
                && Objects.equals(run, that.run)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(findings, format, method, run, version, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamFindingsExport{"
                + "findings="
                + findings
                + ", format="
                + format
                + ", method="
                + method
                + ", run="
                + run
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamFindingsExport}. */
    public static final class Builder {
        private List<RedTeamFindingResponse> findings;
        private String format;
        private String method;
        private RedTeamExportedRun run;
        private Integer version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code findings} property.
         *
         * @param findings the value
         * @return this builder
         */
        public Builder findings(List<RedTeamFindingResponse> findings) {
            this.findings = Utils.mutableList(findings);
            return this;
        }

        /**
         * Adds an item to {@code findings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFindingsItem(RedTeamFindingResponse item) {
            if (this.findings == null) {
                this.findings = new ArrayList<>();
            }
            this.findings.add(item);
            return this;
        }

        /**
         * Always <code>hyperfluid.red_team.findings</code>.
         *
         * @param format the value
         * @return this builder
         */
        public Builder format(String format) {
            this.format = format;
            return this;
        }

        /**
         * The method (ADR-0066 Licence): the skill, its licence and commit.
         *
         * @param method the value
         * @return this builder
         */
        public Builder method(String method) {
            this.method = method;
            return this;
        }

        /**
         * The {@code run} property.
         *
         * @param run the value
         * @return this builder
         */
        public Builder run(RedTeamExportedRun run) {
            this.run = run;
            return this;
        }

        /**
         * The version of this format: 1.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = version;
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
         * The {@code RedTeamFindingsExport}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamFindingsExport build() {
            Utils.checkRequired(findings, "findings");
            Utils.checkRequired(format, "format");
            Utils.checkRequired(method, "method");
            Utils.checkRequired(run, "run");
            Utils.checkRequired(version, "version");
            return new RedTeamFindingsExport(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamFindingsExport}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamFindingsExport fromJson(String json) {
        return Utils.parse(json, RedTeamFindingsExport.class);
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
