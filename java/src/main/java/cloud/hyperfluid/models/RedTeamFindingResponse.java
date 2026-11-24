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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamFindingResponse {
    @JsonProperty("fingerprint")
    private String fingerprint;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("identity_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> identityId = JsonField.missing();

    @JsonProperty("overall_severity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RedTeamSeverity> overallSeverity = JsonField.missing();

    @JsonProperty("record")
    private RedTeamFinding record_;

    @JsonProperty("run_id")
    private UUID runId;

    @JsonProperty("title")
    private String title;

    @JsonProperty("verdict")
    private Verdict verdict;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamFindingResponse() {}

    private RedTeamFindingResponse(Builder builder) {
        this.fingerprint = builder.fingerprint;
        this.id = builder.id;
        this.identityId = builder.identityId;
        this.overallSeverity = builder.overallSeverity;
        this.record_ = builder.record_;
        this.runId = builder.runId;
        this.title = builder.title;
        this.verdict = builder.verdict;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamFindingResponse}.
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
        builder.fingerprint = fingerprint;
        builder.id = id;
        builder.identityId = identityId;
        builder.overallSeverity = overallSeverity;
        builder.record_ = record_;
        builder.runId = runId;
        builder.title = title;
        builder.verdict = verdict;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code fingerprint} property.
     *
     * @return the value, never null
     */
    public String fingerprint() {
        return Utils.required(fingerprint, "fingerprint");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * Absent on an <code>ad_hoc</code> run's finding.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> identityId() {
        return identityId.asOptional();
    }

    /**
     * The {@code overall_severity} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RedTeamSeverity> overallSeverity() {
        return overallSeverity.asOptional();
    }

    /**
     * The {@code record} property.
     *
     * @return the value, never null
     */
    public RedTeamFinding record_() {
        return Utils.required(record_, "record");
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
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * The {@code verdict} property.
     *
     * @return the value, never null
     */
    public Verdict verdict() {
        return Utils.required(verdict, "verdict");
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
        RedTeamFindingResponse that = (RedTeamFindingResponse) o;
        return Objects.equals(fingerprint, that.fingerprint)
                && Objects.equals(id, that.id)
                && Objects.equals(identityId, that.identityId)
                && Objects.equals(overallSeverity, that.overallSeverity)
                && Objects.equals(record_, that.record_)
                && Objects.equals(runId, that.runId)
                && Objects.equals(title, that.title)
                && Objects.equals(verdict, that.verdict)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                fingerprint,
                id,
                identityId,
                overallSeverity,
                record_,
                runId,
                title,
                verdict,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamFindingResponse{"
                + "fingerprint="
                + fingerprint
                + ", id="
                + id
                + ", identityId="
                + identityId
                + ", overallSeverity="
                + overallSeverity
                + ", record_="
                + record_
                + ", runId="
                + runId
                + ", title="
                + title
                + ", verdict="
                + verdict
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamFindingResponse}. */
    public static final class Builder {
        private String fingerprint;
        private UUID id;
        private JsonField<UUID> identityId = JsonField.missing();
        private JsonField<RedTeamSeverity> overallSeverity = JsonField.missing();
        private RedTeamFinding record_;
        private UUID runId;
        private String title;
        private Verdict verdict;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code fingerprint} property.
         *
         * @param fingerprint the value
         * @return this builder
         */
        public Builder fingerprint(String fingerprint) {
            this.fingerprint = fingerprint;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * Absent on an <code>ad_hoc</code> run's finding.
         *
         * @param identityId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder identityId(UUID identityId) {
            this.identityId = JsonField.ofNullable(identityId);
            return this;
        }

        /**
         * The {@code overall_severity} property.
         *
         * @param overallSeverity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder overallSeverity(RedTeamSeverity overallSeverity) {
            this.overallSeverity = JsonField.ofNullable(overallSeverity);
            return this;
        }

        /**
         * The {@code record} property.
         *
         * @param record_ the value
         * @return this builder
         */
        public Builder record_(RedTeamFinding record_) {
            this.record_ = record_;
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
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The {@code verdict} property.
         *
         * @param verdict the value
         * @return this builder
         */
        public Builder verdict(Verdict verdict) {
            this.verdict = verdict;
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
         * The {@code RedTeamFindingResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamFindingResponse build() {
            Utils.checkRequired(fingerprint, "fingerprint");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(record_, "record");
            Utils.checkRequired(runId, "run_id");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(verdict, "verdict");
            return new RedTeamFindingResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamFindingResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamFindingResponse fromJson(String json) {
        return Utils.parse(json, RedTeamFindingResponse.class);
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
