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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Where a delivery goes: the same facts on the three delivery events.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HelmConversionDeliveryAttemptedLog {
    @JsonProperty("base_branch")
    private String baseBranch;

    @JsonProperty("branch")
    private String branch;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("remote_url")
    private String remoteUrl;

    @JsonProperty("requester")
    private UUID requester;

    @JsonProperty("run_id")
    private UUID runId;

    @JsonProperty("write_secret_id")
    private UUID writeSecretId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionDeliveryAttemptedLog() {}

    private HelmConversionDeliveryAttemptedLog(Builder builder) {
        this.baseBranch = builder.baseBranch;
        this.branch = builder.branch;
        this.harborId = builder.harborId;
        this.remoteUrl = builder.remoteUrl;
        this.requester = builder.requester;
        this.runId = builder.runId;
        this.writeSecretId = builder.writeSecretId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionDeliveryAttemptedLog}.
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
        builder.baseBranch = baseBranch;
        builder.branch = branch;
        builder.harborId = harborId;
        builder.remoteUrl = remoteUrl;
        builder.requester = requester;
        builder.runId = runId;
        builder.writeSecretId = writeSecretId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code base_branch} property.
     *
     * @return the value, never null
     */
    public String baseBranch() {
        return Utils.required(baseBranch, "base_branch");
    }

    /**
     * The {@code branch} property.
     *
     * @return the value, never null
     */
    public String branch() {
        return Utils.required(branch, "branch");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code remote_url} property.
     *
     * @return the value, never null
     */
    public String remoteUrl() {
        return Utils.required(remoteUrl, "remote_url");
    }

    /**
     * The {@code requester} property.
     *
     * @return the value, never null
     */
    public UUID requester() {
        return Utils.required(requester, "requester");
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
     * The {@code write_secret_id} property.
     *
     * @return the value, never null
     */
    public UUID writeSecretId() {
        return Utils.required(writeSecretId, "write_secret_id");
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
        HelmConversionDeliveryAttemptedLog that = (HelmConversionDeliveryAttemptedLog) o;
        return Objects.equals(baseBranch, that.baseBranch)
                && Objects.equals(branch, that.branch)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(remoteUrl, that.remoteUrl)
                && Objects.equals(requester, that.requester)
                && Objects.equals(runId, that.runId)
                && Objects.equals(writeSecretId, that.writeSecretId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                baseBranch,
                branch,
                harborId,
                remoteUrl,
                requester,
                runId,
                writeSecretId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionDeliveryAttemptedLog{"
                + "baseBranch="
                + baseBranch
                + ", branch="
                + branch
                + ", harborId="
                + harborId
                + ", remoteUrl="
                + remoteUrl
                + ", requester="
                + requester
                + ", runId="
                + runId
                + ", writeSecretId="
                + writeSecretId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionDeliveryAttemptedLog}. */
    public static final class Builder {
        private String baseBranch;
        private String branch;
        private UUID harborId;
        private String remoteUrl;
        private UUID requester;
        private UUID runId;
        private UUID writeSecretId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code base_branch} property.
         *
         * @param baseBranch the value
         * @return this builder
         */
        public Builder baseBranch(String baseBranch) {
            this.baseBranch = baseBranch;
            return this;
        }

        /**
         * The {@code branch} property.
         *
         * @param branch the value
         * @return this builder
         */
        public Builder branch(String branch) {
            this.branch = branch;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code remote_url} property.
         *
         * @param remoteUrl the value
         * @return this builder
         */
        public Builder remoteUrl(String remoteUrl) {
            this.remoteUrl = remoteUrl;
            return this;
        }

        /**
         * The {@code requester} property.
         *
         * @param requester the value
         * @return this builder
         */
        public Builder requester(UUID requester) {
            this.requester = requester;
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
         * The {@code write_secret_id} property.
         *
         * @param writeSecretId the value
         * @return this builder
         */
        public Builder writeSecretId(UUID writeSecretId) {
            this.writeSecretId = writeSecretId;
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
         * The {@code HelmConversionDeliveryAttemptedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionDeliveryAttemptedLog build() {
            Utils.checkRequired(baseBranch, "base_branch");
            Utils.checkRequired(branch, "branch");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(remoteUrl, "remote_url");
            Utils.checkRequired(requester, "requester");
            Utils.checkRequired(runId, "run_id");
            Utils.checkRequired(writeSecretId, "write_secret_id");
            return new HelmConversionDeliveryAttemptedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionDeliveryAttemptedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionDeliveryAttemptedLog fromJson(String json) {
        return Utils.parse(json, HelmConversionDeliveryAttemptedLog.class);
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
