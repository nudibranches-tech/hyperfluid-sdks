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
 * The channel opt-outs a desktop is created with. The organization's channel rule decides what a
 * session gets; a desktop can only turn a channel off, for good.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateVirtualMachineDesktopBody {
    @JsonProperty("clipboard")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> clipboard = JsonField.missing();

    @JsonProperty("file_transfer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> fileTransfer = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateVirtualMachineDesktopBody() {}

    private CreateVirtualMachineDesktopBody(Builder builder) {
        this.clipboard = builder.clipboard;
        this.fileTransfer = builder.fileTransfer;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateVirtualMachineDesktopBody}.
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
        builder.clipboard = clipboard;
        builder.fileTransfer = fileTransfer;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>false</code> keeps the clipboard off on this desktop whatever the organization allows.
     * Absent (or <code>true</code>) follows the organization's channel rule. <code>true</code> is
     * refused with 422 <code>DESKTOP_POLICY_FORBIDS</code> while the <code>
     * virtual_desktops_clipboard</code> security rule is off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> clipboard() {
        return clipboard.asOptional();
    }

    /**
     * <code>false</code> keeps file transfer and the shared folder off on this desktop whatever the
     * organization allows. Absent (or <code>true</code>) follows the organization's channel rule.
     * <code>true</code> is refused with 422 <code>DESKTOP_POLICY_FORBIDS</code> while the <code>
     * virtual_desktops_file_transfer</code> security rule is off.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> fileTransfer() {
        return fileTransfer.asOptional();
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
        CreateVirtualMachineDesktopBody that = (CreateVirtualMachineDesktopBody) o;
        return Objects.equals(clipboard, that.clipboard)
                && Objects.equals(fileTransfer, that.fileTransfer)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clipboard, fileTransfer, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateVirtualMachineDesktopBody{"
                + "clipboard="
                + clipboard
                + ", fileTransfer="
                + fileTransfer
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateVirtualMachineDesktopBody}. */
    public static final class Builder {
        private JsonField<Boolean> clipboard = JsonField.missing();
        private JsonField<Boolean> fileTransfer = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>false</code> keeps the clipboard off on this desktop whatever the organization
         * allows. Absent (or <code>true</code>) follows the organization's channel rule. <code>true
         * </code> is refused with 422 <code>DESKTOP_POLICY_FORBIDS</code> while the <code>
         * virtual_desktops_clipboard</code> security rule is off.
         *
         * @param clipboard the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clipboard(Boolean clipboard) {
            this.clipboard = JsonField.ofNullable(clipboard);
            return this;
        }

        /**
         * <code>false</code> keeps file transfer and the shared folder off on this desktop whatever
         * the organization allows. Absent (or <code>true</code>) follows the organization's channel
         * rule. <code>true</code> is refused with 422 <code>DESKTOP_POLICY_FORBIDS</code> while the
         * <code>virtual_desktops_file_transfer</code> security rule is off.
         *
         * @param fileTransfer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fileTransfer(Boolean fileTransfer) {
            this.fileTransfer = JsonField.ofNullable(fileTransfer);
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
         * The {@code CreateVirtualMachineDesktopBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateVirtualMachineDesktopBody build() {
            return new CreateVirtualMachineDesktopBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateVirtualMachineDesktopBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateVirtualMachineDesktopBody fromJson(String json) {
        return Utils.parse(json, CreateVirtualMachineDesktopBody.class);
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
