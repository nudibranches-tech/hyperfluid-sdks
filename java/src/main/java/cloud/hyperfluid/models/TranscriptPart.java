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
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * One piece of what the Builder did, in order.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = TranscriptPart.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = TranscriptPart.Message.class, name = "message"),
    @JsonSubTypes.Type(value = TranscriptPart.Command.class, name = "command"),
    @JsonSubTypes.Type(value = TranscriptPart.Edit.class, name = "edit"),
    @JsonSubTypes.Type(value = TranscriptPart.Omitted.class, name = "omitted")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class TranscriptPart {

    private TranscriptPart() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code message} variant.
     *
     * @return whether it is
     */
    public final boolean isMessage() {
        return this instanceof Message;
    }

    /**
     * This value as the {@code message} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Message asMessage() {
        if (this instanceof Message) {
            return (Message) this;
        }
        throw new IllegalStateException("not the message variant: " + kind());
    }

    /**
     * Whether this is the {@code command} variant.
     *
     * @return whether it is
     */
    public final boolean isCommand() {
        return this instanceof Command;
    }

    /**
     * This value as the {@code command} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Command asCommand() {
        if (this instanceof Command) {
            return (Command) this;
        }
        throw new IllegalStateException("not the command variant: " + kind());
    }

    /**
     * Whether this is the {@code edit} variant.
     *
     * @return whether it is
     */
    public final boolean isEdit() {
        return this instanceof Edit;
    }

    /**
     * This value as the {@code edit} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Edit asEdit() {
        if (this instanceof Edit) {
            return (Edit) this;
        }
        throw new IllegalStateException("not the edit variant: " + kind());
    }

    /**
     * Whether this is the {@code omitted} variant.
     *
     * @return whether it is
     */
    public final boolean isOmitted() {
        return this instanceof Omitted;
    }

    /**
     * This value as the {@code omitted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Omitted asOmitted() {
        if (this instanceof Omitted) {
            return (Omitted) this;
        }
        throw new IllegalStateException("not the omitted variant: " + kind());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + kind());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code message} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMessage(TranscriptPartMessageVariant value);

        /**
         * Visits the {@code command} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCommand(TranscriptPartCommandVariant value);

        /**
         * Visits the {@code edit} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEdit(TranscriptPartEditVariant value);

        /**
         * Visits the {@code omitted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitOmitted(TranscriptPartOmittedVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown TranscriptPart variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code TranscriptPart}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TranscriptPart fromJson(String json) {
        return Utils.parse(json, TranscriptPart.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code message} variant. */
    @JsonTypeName("message")
    public static final class Message extends TranscriptPart {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private TranscriptPartMessageVariant data;

        private Message() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Message(TranscriptPartMessageVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Message of(TranscriptPartMessageVariant data) {
            return new Message(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "message";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public TranscriptPartMessageVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Message that = (Message) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Message{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMessage(data);
        }
    }

    /** The {@code command} variant. */
    @JsonTypeName("command")
    public static final class Command extends TranscriptPart {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private TranscriptPartCommandVariant data;

        private Command() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Command(TranscriptPartCommandVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Command of(TranscriptPartCommandVariant data) {
            return new Command(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "command";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public TranscriptPartCommandVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Command that = (Command) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Command{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCommand(data);
        }
    }

    /** The {@code edit} variant. */
    @JsonTypeName("edit")
    public static final class Edit extends TranscriptPart {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private TranscriptPartEditVariant data;

        private Edit() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Edit(TranscriptPartEditVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Edit of(TranscriptPartEditVariant data) {
            return new Edit(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "edit";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public TranscriptPartEditVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Edit that = (Edit) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Edit{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEdit(data);
        }
    }

    /** The {@code omitted} variant. */
    @JsonTypeName("omitted")
    public static final class Omitted extends TranscriptPart {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private TranscriptPartOmittedVariant data;

        private Omitted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Omitted(TranscriptPartOmittedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Omitted of(TranscriptPartOmittedVariant data) {
            return new Omitted(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "omitted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public TranscriptPartOmittedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Omitted that = (Omitted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Omitted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitOmitted(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends TranscriptPart {
        @JsonProperty("kind")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("kind")
        public String kind() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
