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

/**
 * A server the platform offers to the organization.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpOfferedServer {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("certifications")
    private List<McpCertificationView> certifications;

    @JsonProperty("credential_mode")
    private McpCredentialMode credentialMode;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("entry")
    private String entry;

    @JsonProperty("limits")
    private McpEffectiveLimits limits;

    @JsonProperty("missing_certifications")
    private List<String> missingCertifications;

    @JsonProperty("origin")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> origin = JsonField.missing();

    @JsonProperty("publisher")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> publisher = JsonField.missing();

    @JsonProperty("run_by_platform")
    private Boolean runByPlatform;

    @JsonProperty("server")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> server = JsonField.missing();

    @JsonProperty("suggested_name")
    private String suggestedName;

    @JsonProperty("suspended_by_platform")
    private Boolean suspendedByPlatform;

    @JsonProperty("target_generation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> targetGeneration = JsonField.missing();

    @JsonProperty("tools")
    private List<McpOfferedTool> tools;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpOfferedServer() {}

    private McpOfferedServer(Builder builder) {
        this.available = builder.available;
        this.certifications = Utils.copyList(builder.certifications);
        this.credentialMode = builder.credentialMode;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.entry = builder.entry;
        this.limits = builder.limits;
        this.missingCertifications = Utils.copyList(builder.missingCertifications);
        this.origin = builder.origin;
        this.publisher = builder.publisher;
        this.runByPlatform = builder.runByPlatform;
        this.server = builder.server;
        this.suggestedName = builder.suggestedName;
        this.suspendedByPlatform = builder.suspendedByPlatform;
        this.targetGeneration = builder.targetGeneration;
        this.tools = Utils.copyList(builder.tools);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpOfferedServer}.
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
        builder.available = available;
        builder.certifications = Utils.mutableList(certifications);
        builder.credentialMode = credentialMode;
        builder.description = description;
        builder.displayName = displayName;
        builder.entry = entry;
        builder.limits = limits;
        builder.missingCertifications = Utils.mutableList(missingCertifications);
        builder.origin = origin;
        builder.publisher = publisher;
        builder.runByPlatform = runByPlatform;
        builder.server = server;
        builder.suggestedName = suggestedName;
        builder.suspendedByPlatform = suspendedByPlatform;
        builder.targetGeneration = targetGeneration;
        builder.tools = Utils.mutableList(tools);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the platform can serve it now.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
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
     * The {@code credential_mode} property.
     *
     * @return the value, never null
     */
    public McpCredentialMode credentialMode() {
        return Utils.required(credentialMode, "credential_mode");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code display_name} property.
     *
     * @return the value, never null
     */
    public String displayName() {
        return Utils.required(displayName, "display_name");
    }

    /**
     * Name of the catalog entry.
     *
     * @return the value, never null
     */
    public String entry() {
        return Utils.required(entry, "entry");
    }

    /**
     * The {@code limits} property.
     *
     * @return the value, never null
     */
    public McpEffectiveLimits limits() {
        return Utils.required(limits, "limits");
    }

    /**
     * Certifications the organization requires and this server does not have.
     *
     * @return the value, never null
     */
    public List<String> missingCertifications() {
        return Utils.required(missingCertifications, "missing_certifications");
    }

    /**
     * Public address the organization's credential is sent to. <code>null</code> for a server run
     * by the platform.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> origin() {
        return origin.asOptional();
    }

    /**
     * The {@code publisher} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> publisher() {
        return publisher.asOptional();
    }

    /**
     * Whether the server runs on this platform rather than at a third party.
     *
     * @return the value, never null
     */
    public Boolean runByPlatform() {
        return Utils.required(runByPlatform, "run_by_platform");
    }

    /**
     * Name of the organization's server for this entry, when it has one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> server() {
        return server.asOptional();
    }

    /**
     * A name no server of the organization ever had.
     *
     * @return the value, never null
     */
    public String suggestedName() {
        return Utils.required(suggestedName, "suggested_name");
    }

    /**
     * The {@code suspended_by_platform} property.
     *
     * @return the value, never null
     */
    public Boolean suspendedByPlatform() {
        return Utils.required(suspendedByPlatform, "suspended_by_platform");
    }

    /**
     * Send it back with the organization's credential.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> targetGeneration() {
        return targetGeneration.asOptional();
    }

    /**
     * The approved tools.
     *
     * @return the value, never null
     */
    public List<McpOfferedTool> tools() {
        return Utils.required(tools, "tools");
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
        McpOfferedServer that = (McpOfferedServer) o;
        return Objects.equals(available, that.available)
                && Objects.equals(certifications, that.certifications)
                && Objects.equals(credentialMode, that.credentialMode)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(entry, that.entry)
                && Objects.equals(limits, that.limits)
                && Objects.equals(missingCertifications, that.missingCertifications)
                && Objects.equals(origin, that.origin)
                && Objects.equals(publisher, that.publisher)
                && Objects.equals(runByPlatform, that.runByPlatform)
                && Objects.equals(server, that.server)
                && Objects.equals(suggestedName, that.suggestedName)
                && Objects.equals(suspendedByPlatform, that.suspendedByPlatform)
                && Objects.equals(targetGeneration, that.targetGeneration)
                && Objects.equals(tools, that.tools)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                certifications,
                credentialMode,
                description,
                displayName,
                entry,
                limits,
                missingCertifications,
                origin,
                publisher,
                runByPlatform,
                server,
                suggestedName,
                suspendedByPlatform,
                targetGeneration,
                tools,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "McpOfferedServer{"
                + "available="
                + available
                + ", certifications="
                + certifications
                + ", credentialMode="
                + credentialMode
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", entry="
                + entry
                + ", limits="
                + limits
                + ", missingCertifications="
                + missingCertifications
                + ", origin="
                + origin
                + ", publisher="
                + publisher
                + ", runByPlatform="
                + runByPlatform
                + ", server="
                + server
                + ", suggestedName="
                + suggestedName
                + ", suspendedByPlatform="
                + suspendedByPlatform
                + ", targetGeneration="
                + targetGeneration
                + ", tools="
                + tools
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpOfferedServer}. */
    public static final class Builder {
        private Boolean available;
        private List<McpCertificationView> certifications;
        private McpCredentialMode credentialMode;
        private JsonField<String> description = JsonField.missing();
        private String displayName;
        private String entry;
        private McpEffectiveLimits limits;
        private List<String> missingCertifications;
        private JsonField<String> origin = JsonField.missing();
        private JsonField<String> publisher = JsonField.missing();
        private Boolean runByPlatform;
        private JsonField<String> server = JsonField.missing();
        private String suggestedName;
        private Boolean suspendedByPlatform;
        private JsonField<Long> targetGeneration = JsonField.missing();
        private List<McpOfferedTool> tools;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the platform can serve it now.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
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
         * The {@code credential_mode} property.
         *
         * @param credentialMode the value
         * @return this builder
         */
        public Builder credentialMode(McpCredentialMode credentialMode) {
            this.credentialMode = credentialMode;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code display_name} property.
         *
         * @param displayName the value
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * Name of the catalog entry.
         *
         * @param entry the value
         * @return this builder
         */
        public Builder entry(String entry) {
            this.entry = entry;
            return this;
        }

        /**
         * The {@code limits} property.
         *
         * @param limits the value
         * @return this builder
         */
        public Builder limits(McpEffectiveLimits limits) {
            this.limits = limits;
            return this;
        }

        /**
         * Certifications the organization requires and this server does not have.
         *
         * @param missingCertifications the value
         * @return this builder
         */
        public Builder missingCertifications(List<String> missingCertifications) {
            this.missingCertifications = Utils.mutableList(missingCertifications);
            return this;
        }

        /**
         * Adds an item to {@code missing_certifications}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMissingCertificationsItem(String item) {
            if (this.missingCertifications == null) {
                this.missingCertifications = new ArrayList<>();
            }
            this.missingCertifications.add(item);
            return this;
        }

        /**
         * Public address the organization's credential is sent to. <code>null</code> for a server
         * run by the platform.
         *
         * @param origin the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder origin(String origin) {
            this.origin = JsonField.ofNullable(origin);
            return this;
        }

        /**
         * The {@code publisher} property.
         *
         * @param publisher the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder publisher(String publisher) {
            this.publisher = JsonField.ofNullable(publisher);
            return this;
        }

        /**
         * Whether the server runs on this platform rather than at a third party.
         *
         * @param runByPlatform the value
         * @return this builder
         */
        public Builder runByPlatform(Boolean runByPlatform) {
            this.runByPlatform = runByPlatform;
            return this;
        }

        /**
         * Name of the organization's server for this entry, when it has one.
         *
         * @param server the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder server(String server) {
            this.server = JsonField.ofNullable(server);
            return this;
        }

        /**
         * A name no server of the organization ever had.
         *
         * @param suggestedName the value
         * @return this builder
         */
        public Builder suggestedName(String suggestedName) {
            this.suggestedName = suggestedName;
            return this;
        }

        /**
         * The {@code suspended_by_platform} property.
         *
         * @param suspendedByPlatform the value
         * @return this builder
         */
        public Builder suspendedByPlatform(Boolean suspendedByPlatform) {
            this.suspendedByPlatform = suspendedByPlatform;
            return this;
        }

        /**
         * Send it back with the organization's credential.
         *
         * @param targetGeneration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetGeneration(Long targetGeneration) {
            this.targetGeneration = JsonField.ofNullable(targetGeneration);
            return this;
        }

        /**
         * The approved tools.
         *
         * @param tools the value
         * @return this builder
         */
        public Builder tools(List<McpOfferedTool> tools) {
            this.tools = Utils.mutableList(tools);
            return this;
        }

        /**
         * Adds an item to {@code tools}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolsItem(McpOfferedTool item) {
            if (this.tools == null) {
                this.tools = new ArrayList<>();
            }
            this.tools.add(item);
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
         * The {@code McpOfferedServer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpOfferedServer build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(certifications, "certifications");
            Utils.checkRequired(credentialMode, "credential_mode");
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(entry, "entry");
            Utils.checkRequired(limits, "limits");
            Utils.checkRequired(missingCertifications, "missing_certifications");
            Utils.checkRequired(runByPlatform, "run_by_platform");
            Utils.checkRequired(suggestedName, "suggested_name");
            Utils.checkRequired(suspendedByPlatform, "suspended_by_platform");
            Utils.checkRequired(tools, "tools");
            return new McpOfferedServer(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpOfferedServer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpOfferedServer fromJson(String json) {
        return Utils.parse(json, McpOfferedServer.class);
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
