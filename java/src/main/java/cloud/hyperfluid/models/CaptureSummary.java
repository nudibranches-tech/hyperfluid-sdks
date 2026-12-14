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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A Build's capture as the Build shows it (<code>BuildView.capture</code>): "Capture · 8 renders ·
 * 1 finding", "Capture failed", or "Not captured · &lt;why&gt;".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CaptureSummary {
    @JsonProperty("captured_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> capturedAt = JsonField.missing();

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("findings")
    private Integer findings;

    @JsonProperty("mode")
    private CaptureMode mode;

    @JsonProperty("not_captured")
    private Integer notCaptured;

    @JsonProperty("renders")
    private Integer renders;

    @JsonProperty("report")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> report = JsonField.missing();

    @JsonProperty("requested_at")
    private OffsetDateTime requestedAt;

    @JsonProperty("screens")
    private Integer screens;

    @JsonProperty("status")
    private CaptureStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CaptureSummary() {}

    private CaptureSummary(Builder builder) {
        this.capturedAt = builder.capturedAt;
        this.error = builder.error;
        this.findings = builder.findings;
        this.mode = builder.mode;
        this.notCaptured = builder.notCaptured;
        this.renders = builder.renders;
        this.report = builder.report;
        this.requestedAt = builder.requestedAt;
        this.screens = builder.screens;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CaptureSummary}.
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
        builder.capturedAt = capturedAt;
        builder.error = error;
        builder.findings = findings;
        builder.mode = mode;
        builder.notCaptured = notCaptured;
        builder.renders = renders;
        builder.report = report;
        builder.requestedAt = requestedAt;
        builder.screens = screens;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When the results were kept.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> capturedAt() {
        return capturedAt.asOptional();
    }

    /**
     * Why it failed or was not taken, in words.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * Check findings over every render.
     *
     * @return the value, never null
     */
    public Integer findings() {
        return Utils.required(findings, "findings");
    }

    /**
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public CaptureMode mode() {
        return Utils.required(mode, "mode");
    }

    /**
     * Screen-states not rendered (no sign-in, no fixture, not found), each with its reason.
     *
     * @return the value, never null
     */
    public Integer notCaptured() {
        return Utils.required(notCaptured, "not_captured");
    }

    /**
     * Renders taken.
     *
     * @return the value, never null
     */
    public Integer renders() {
        return Utils.required(renders, "renders");
    }

    /**
     * What the job said of itself (the commit status <code>yggdrasil/capture</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> report() {
        return report.asOptional();
    }

    /**
     * The {@code requested_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime requestedAt() {
        return Utils.required(requestedAt, "requested_at");
    }

    /**
     * Screens rendered.
     *
     * @return the value, never null
     */
    public Integer screens() {
        return Utils.required(screens, "screens");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public CaptureStatus status() {
        return Utils.required(status, "status");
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
        CaptureSummary that = (CaptureSummary) o;
        return Objects.equals(capturedAt, that.capturedAt)
                && Objects.equals(error, that.error)
                && Objects.equals(findings, that.findings)
                && Objects.equals(mode, that.mode)
                && Objects.equals(notCaptured, that.notCaptured)
                && Objects.equals(renders, that.renders)
                && Objects.equals(report, that.report)
                && Objects.equals(requestedAt, that.requestedAt)
                && Objects.equals(screens, that.screens)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                capturedAt,
                error,
                findings,
                mode,
                notCaptured,
                renders,
                report,
                requestedAt,
                screens,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CaptureSummary{"
                + "capturedAt="
                + capturedAt
                + ", error="
                + error
                + ", findings="
                + findings
                + ", mode="
                + mode
                + ", notCaptured="
                + notCaptured
                + ", renders="
                + renders
                + ", report="
                + report
                + ", requestedAt="
                + requestedAt
                + ", screens="
                + screens
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CaptureSummary}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> capturedAt = JsonField.missing();
        private JsonField<String> error = JsonField.missing();
        private Integer findings;
        private CaptureMode mode;
        private Integer notCaptured;
        private Integer renders;
        private JsonField<String> report = JsonField.missing();
        private OffsetDateTime requestedAt;
        private Integer screens;
        private CaptureStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When the results were kept.
         *
         * @param capturedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder capturedAt(OffsetDateTime capturedAt) {
            this.capturedAt = JsonField.ofNullable(capturedAt);
            return this;
        }

        /**
         * Why it failed or was not taken, in words.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * Check findings over every render.
         *
         * @param findings the value
         * @return this builder
         */
        public Builder findings(Integer findings) {
            this.findings = findings;
            return this;
        }

        /**
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(CaptureMode mode) {
            this.mode = mode;
            return this;
        }

        /**
         * Screen-states not rendered (no sign-in, no fixture, not found), each with its reason.
         *
         * @param notCaptured the value
         * @return this builder
         */
        public Builder notCaptured(Integer notCaptured) {
            this.notCaptured = notCaptured;
            return this;
        }

        /**
         * Renders taken.
         *
         * @param renders the value
         * @return this builder
         */
        public Builder renders(Integer renders) {
            this.renders = renders;
            return this;
        }

        /**
         * What the job said of itself (the commit status <code>yggdrasil/capture</code>).
         *
         * @param report the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder report(String report) {
            this.report = JsonField.ofNullable(report);
            return this;
        }

        /**
         * The {@code requested_at} property.
         *
         * @param requestedAt the value
         * @return this builder
         */
        public Builder requestedAt(OffsetDateTime requestedAt) {
            this.requestedAt = requestedAt;
            return this;
        }

        /**
         * Screens rendered.
         *
         * @param screens the value
         * @return this builder
         */
        public Builder screens(Integer screens) {
            this.screens = screens;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(CaptureStatus status) {
            this.status = status;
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
         * The {@code CaptureSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CaptureSummary build() {
            Utils.checkRequired(findings, "findings");
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(notCaptured, "not_captured");
            Utils.checkRequired(renders, "renders");
            Utils.checkRequired(requestedAt, "requested_at");
            Utils.checkRequired(screens, "screens");
            Utils.checkRequired(status, "status");
            return new CaptureSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code CaptureSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CaptureSummary fromJson(String json) {
        return Utils.parse(json, CaptureSummary.class);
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
