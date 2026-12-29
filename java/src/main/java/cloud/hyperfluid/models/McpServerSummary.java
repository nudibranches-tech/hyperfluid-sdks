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
public final class McpServerSummary {
    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("entry")
    private String entry;

    @JsonProperty("missing_certifications")
    private List<String> missingCertifications;

    @JsonProperty("name")
    private String name;

    @JsonProperty("publisher")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> publisher = JsonField.missing();

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("state")
    private McpServerState state;

    @JsonProperty("tools_approved")
    private Long toolsApproved;

    @JsonProperty("tools_enabled")
    private Long toolsEnabled;

    @JsonProperty("write_tools_enabled")
    private Long writeToolsEnabled;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpServerSummary() {}

    private McpServerSummary(Builder builder) {
        this.displayName = builder.displayName;
        this.entry = builder.entry;
        this.missingCertifications = Utils.copyList(builder.missingCertifications);
        this.name = builder.name;
        this.publisher = builder.publisher;
        this.reason = builder.reason;
        this.state = builder.state;
        this.toolsApproved = builder.toolsApproved;
        this.toolsEnabled = builder.toolsEnabled;
        this.writeToolsEnabled = builder.writeToolsEnabled;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpServerSummary}.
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
        builder.displayName = displayName;
        builder.entry = entry;
        builder.missingCertifications = Utils.mutableList(missingCertifications);
        builder.name = name;
        builder.publisher = publisher;
        builder.reason = reason;
        builder.state = state;
        builder.toolsApproved = toolsApproved;
        builder.toolsEnabled = toolsEnabled;
        builder.writeToolsEnabled = writeToolsEnabled;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code entry} property.
     *
     * @return the value, never null
     */
    public String entry() {
        return Utils.required(entry, "entry");
    }

    /**
     * The {@code missing_certifications} property.
     *
     * @return the value, never null
     */
    public List<String> missingCertifications() {
        return Utils.required(missingCertifications, "missing_certifications");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
     * The platform's word for <code>state</code>.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public McpServerState state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code tools_approved} property.
     *
     * @return the value, never null
     */
    public Long toolsApproved() {
        return Utils.required(toolsApproved, "tools_approved");
    }

    /**
     * The {@code tools_enabled} property.
     *
     * @return the value, never null
     */
    public Long toolsEnabled() {
        return Utils.required(toolsEnabled, "tools_enabled");
    }

    /**
     * The {@code write_tools_enabled} property.
     *
     * @return the value, never null
     */
    public Long writeToolsEnabled() {
        return Utils.required(writeToolsEnabled, "write_tools_enabled");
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
        McpServerSummary that = (McpServerSummary) o;
        return Objects.equals(displayName, that.displayName)
                && Objects.equals(entry, that.entry)
                && Objects.equals(missingCertifications, that.missingCertifications)
                && Objects.equals(name, that.name)
                && Objects.equals(publisher, that.publisher)
                && Objects.equals(reason, that.reason)
                && Objects.equals(state, that.state)
                && Objects.equals(toolsApproved, that.toolsApproved)
                && Objects.equals(toolsEnabled, that.toolsEnabled)
                && Objects.equals(writeToolsEnabled, that.writeToolsEnabled)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                displayName,
                entry,
                missingCertifications,
                name,
                publisher,
                reason,
                state,
                toolsApproved,
                toolsEnabled,
                writeToolsEnabled,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "McpServerSummary{"
                + "displayName="
                + displayName
                + ", entry="
                + entry
                + ", missingCertifications="
                + missingCertifications
                + ", name="
                + name
                + ", publisher="
                + publisher
                + ", reason="
                + reason
                + ", state="
                + state
                + ", toolsApproved="
                + toolsApproved
                + ", toolsEnabled="
                + toolsEnabled
                + ", writeToolsEnabled="
                + writeToolsEnabled
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpServerSummary}. */
    public static final class Builder {
        private String displayName;
        private String entry;
        private List<String> missingCertifications;
        private String name;
        private JsonField<String> publisher = JsonField.missing();
        private String reason;
        private McpServerState state;
        private Long toolsApproved;
        private Long toolsEnabled;
        private Long writeToolsEnabled;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code entry} property.
         *
         * @param entry the value
         * @return this builder
         */
        public Builder entry(String entry) {
            this.entry = entry;
            return this;
        }

        /**
         * The {@code missing_certifications} property.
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
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The platform's word for <code>state</code>.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(McpServerState state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code tools_approved} property.
         *
         * @param toolsApproved the value
         * @return this builder
         */
        public Builder toolsApproved(Long toolsApproved) {
            this.toolsApproved = toolsApproved;
            return this;
        }

        /**
         * The {@code tools_enabled} property.
         *
         * @param toolsEnabled the value
         * @return this builder
         */
        public Builder toolsEnabled(Long toolsEnabled) {
            this.toolsEnabled = toolsEnabled;
            return this;
        }

        /**
         * The {@code write_tools_enabled} property.
         *
         * @param writeToolsEnabled the value
         * @return this builder
         */
        public Builder writeToolsEnabled(Long writeToolsEnabled) {
            this.writeToolsEnabled = writeToolsEnabled;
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
         * The {@code McpServerSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpServerSummary build() {
            Utils.checkRequired(displayName, "display_name");
            Utils.checkRequired(entry, "entry");
            Utils.checkRequired(missingCertifications, "missing_certifications");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(toolsApproved, "tools_approved");
            Utils.checkRequired(toolsEnabled, "tools_enabled");
            Utils.checkRequired(writeToolsEnabled, "write_tools_enabled");
            return new McpServerSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpServerSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpServerSummary fromJson(String json) {
        return Utils.parse(json, McpServerSummary.class);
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
