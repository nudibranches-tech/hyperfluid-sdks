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
public final class McpServerDetail {
    @JsonProperty("all_approved_tools")
    private Boolean allApprovedTools;

    @JsonProperty("certifications")
    private List<McpCertificationView> certifications;

    @JsonProperty("connection_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> connectionUrl = JsonField.missing();

    @JsonProperty("credential")
    private McpServerCredentialView credential;

    @JsonProperty("effective_limits")
    private McpEffectiveLimits effectiveLimits;

    @JsonProperty("generation")
    private Long generation;

    @JsonProperty("limits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<McpLimits> limits = JsonField.missing();

    @JsonProperty("platform_limits")
    private McpEffectiveLimits platformLimits;

    @JsonProperty("summary")
    private McpServerSummary summary;

    @JsonProperty("target_generation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> targetGeneration = JsonField.missing();

    @JsonProperty("tools")
    private List<McpServerTool> tools;

    @JsonProperty("write_tools_allowed")
    private Boolean writeToolsAllowed;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpServerDetail() {}

    private McpServerDetail(Builder builder) {
        this.allApprovedTools = builder.allApprovedTools;
        this.certifications = Utils.copyList(builder.certifications);
        this.connectionUrl = builder.connectionUrl;
        this.credential = builder.credential;
        this.effectiveLimits = builder.effectiveLimits;
        this.generation = builder.generation;
        this.limits = builder.limits;
        this.platformLimits = builder.platformLimits;
        this.summary = builder.summary;
        this.targetGeneration = builder.targetGeneration;
        this.tools = Utils.copyList(builder.tools);
        this.writeToolsAllowed = builder.writeToolsAllowed;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpServerDetail}.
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
        builder.allApprovedTools = allApprovedTools;
        builder.certifications = Utils.mutableList(certifications);
        builder.connectionUrl = connectionUrl;
        builder.credential = credential;
        builder.effectiveLimits = effectiveLimits;
        builder.generation = generation;
        builder.limits = limits;
        builder.platformLimits = platformLimits;
        builder.summary = summary;
        builder.targetGeneration = targetGeneration;
        builder.tools = Utils.mutableList(tools);
        builder.writeToolsAllowed = writeToolsAllowed;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code all_approved_tools} property.
     *
     * @return the value, never null
     */
    public Boolean allApprovedTools() {
        return Utils.required(allApprovedTools, "all_approved_tools");
    }

    /**
     * The {@code certifications} property.
     *
     * @return the value, never null
     */
    public List<McpCertificationView> certifications() {
        return Utils.required(certifications, "certifications");
    }

    /**
     * Address for an agent, <code>null</code> when the installation publishes no gateway.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> connectionUrl() {
        return connectionUrl.asOptional();
    }

    /**
     * The {@code credential} property.
     *
     * @return the value, never null
     */
    public McpServerCredentialView credential() {
        return Utils.required(credential, "credential");
    }

    /**
     * The {@code effective_limits} property.
     *
     * @return the value, never null
     */
    public McpEffectiveLimits effectiveLimits() {
        return Utils.required(effectiveLimits, "effective_limits");
    }

    /**
     * Send it back with an update.
     *
     * @return the value, never null
     */
    public Long generation() {
        return Utils.required(generation, "generation");
    }

    /**
     * The {@code limits} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<McpLimits> limits() {
        return limits.asOptional();
    }

    /**
     * The {@code platform_limits} property.
     *
     * @return the value, never null
     */
    public McpEffectiveLimits platformLimits() {
        return Utils.required(platformLimits, "platform_limits");
    }

    /**
     * The {@code summary} property.
     *
     * @return the value, never null
     */
    public McpServerSummary summary() {
        return Utils.required(summary, "summary");
    }

    /**
     * Send it back with a credential.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> targetGeneration() {
        return targetGeneration.asOptional();
    }

    /**
     * Every approved tool, and the enabled ones that are not any more.
     *
     * @return the value, never null
     */
    public List<McpServerTool> tools() {
        return Utils.required(tools, "tools");
    }

    /**
     * The {@code write_tools_allowed} property.
     *
     * @return the value, never null
     */
    public Boolean writeToolsAllowed() {
        return Utils.required(writeToolsAllowed, "write_tools_allowed");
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
        McpServerDetail that = (McpServerDetail) o;
        return Objects.equals(allApprovedTools, that.allApprovedTools)
                && Objects.equals(certifications, that.certifications)
                && Objects.equals(connectionUrl, that.connectionUrl)
                && Objects.equals(credential, that.credential)
                && Objects.equals(effectiveLimits, that.effectiveLimits)
                && Objects.equals(generation, that.generation)
                && Objects.equals(limits, that.limits)
                && Objects.equals(platformLimits, that.platformLimits)
                && Objects.equals(summary, that.summary)
                && Objects.equals(targetGeneration, that.targetGeneration)
                && Objects.equals(tools, that.tools)
                && Objects.equals(writeToolsAllowed, that.writeToolsAllowed)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allApprovedTools,
                certifications,
                connectionUrl,
                credential,
                effectiveLimits,
                generation,
                limits,
                platformLimits,
                summary,
                targetGeneration,
                tools,
                writeToolsAllowed,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "McpServerDetail{"
                + "allApprovedTools="
                + allApprovedTools
                + ", certifications="
                + certifications
                + ", connectionUrl="
                + connectionUrl
                + ", credential="
                + credential
                + ", effectiveLimits="
                + effectiveLimits
                + ", generation="
                + generation
                + ", limits="
                + limits
                + ", platformLimits="
                + platformLimits
                + ", summary="
                + summary
                + ", targetGeneration="
                + targetGeneration
                + ", tools="
                + tools
                + ", writeToolsAllowed="
                + writeToolsAllowed
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpServerDetail}. */
    public static final class Builder {
        private Boolean allApprovedTools;
        private List<McpCertificationView> certifications;
        private JsonField<String> connectionUrl = JsonField.missing();
        private McpServerCredentialView credential;
        private McpEffectiveLimits effectiveLimits;
        private Long generation;
        private JsonField<McpLimits> limits = JsonField.missing();
        private McpEffectiveLimits platformLimits;
        private McpServerSummary summary;
        private JsonField<Long> targetGeneration = JsonField.missing();
        private List<McpServerTool> tools;
        private Boolean writeToolsAllowed;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code all_approved_tools} property.
         *
         * @param allApprovedTools the value
         * @return this builder
         */
        public Builder allApprovedTools(Boolean allApprovedTools) {
            this.allApprovedTools = allApprovedTools;
            return this;
        }

        /**
         * The {@code certifications} property.
         *
         * @param certifications the value
         * @return this builder
         */
        public Builder certifications(List<McpCertificationView> certifications) {
            this.certifications = Utils.mutableList(certifications);
            return this;
        }

        /**
         * Adds an item to {@code certifications}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCertificationsItem(McpCertificationView item) {
            if (this.certifications == null) {
                this.certifications = new ArrayList<>();
            }
            this.certifications.add(item);
            return this;
        }

        /**
         * Address for an agent, <code>null</code> when the installation publishes no gateway.
         *
         * @param connectionUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder connectionUrl(String connectionUrl) {
            this.connectionUrl = JsonField.ofNullable(connectionUrl);
            return this;
        }

        /**
         * The {@code credential} property.
         *
         * @param credential the value
         * @return this builder
         */
        public Builder credential(McpServerCredentialView credential) {
            this.credential = credential;
            return this;
        }

        /**
         * The {@code effective_limits} property.
         *
         * @param effectiveLimits the value
         * @return this builder
         */
        public Builder effectiveLimits(McpEffectiveLimits effectiveLimits) {
            this.effectiveLimits = effectiveLimits;
            return this;
        }

        /**
         * Send it back with an update.
         *
         * @param generation the value
         * @return this builder
         */
        public Builder generation(Long generation) {
            this.generation = generation;
            return this;
        }

        /**
         * The {@code limits} property.
         *
         * @param limits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limits(McpLimits limits) {
            this.limits = JsonField.ofNullable(limits);
            return this;
        }

        /**
         * The {@code platform_limits} property.
         *
         * @param platformLimits the value
         * @return this builder
         */
        public Builder platformLimits(McpEffectiveLimits platformLimits) {
            this.platformLimits = platformLimits;
            return this;
        }

        /**
         * The {@code summary} property.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(McpServerSummary summary) {
            this.summary = summary;
            return this;
        }

        /**
         * Send it back with a credential.
         *
         * @param targetGeneration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetGeneration(Long targetGeneration) {
            this.targetGeneration = JsonField.ofNullable(targetGeneration);
            return this;
        }

        /**
         * Every approved tool, and the enabled ones that are not any more.
         *
         * @param tools the value
         * @return this builder
         */
        public Builder tools(List<McpServerTool> tools) {
            this.tools = Utils.mutableList(tools);
            return this;
        }

        /**
         * Adds an item to {@code tools}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolsItem(McpServerTool item) {
            if (this.tools == null) {
                this.tools = new ArrayList<>();
            }
            this.tools.add(item);
            return this;
        }

        /**
         * The {@code write_tools_allowed} property.
         *
         * @param writeToolsAllowed the value
         * @return this builder
         */
        public Builder writeToolsAllowed(Boolean writeToolsAllowed) {
            this.writeToolsAllowed = writeToolsAllowed;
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
         * The {@code McpServerDetail}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpServerDetail build() {
            Utils.checkRequired(allApprovedTools, "all_approved_tools");
            Utils.checkRequired(certifications, "certifications");
            Utils.checkRequired(credential, "credential");
            Utils.checkRequired(effectiveLimits, "effective_limits");
            Utils.checkRequired(generation, "generation");
            Utils.checkRequired(platformLimits, "platform_limits");
            Utils.checkRequired(summary, "summary");
            Utils.checkRequired(tools, "tools");
            Utils.checkRequired(writeToolsAllowed, "write_tools_allowed");
            return new McpServerDetail(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpServerDetail}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpServerDetail fromJson(String json) {
        return Utils.parse(json, McpServerDetail.class);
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
