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
 * One renderable piece of an agent turn. opencode emits a rich part stream (prose, reasoning, tool
 * calls, filesystem patches); we surface the agentic ones so the UI can show what the agent DID —
 * files read/edited, commands run, diffs applied — not just its final prose. <code>kind</code> is
 * the discriminator.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = MessagePart.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = MessagePart.Text.class, name = "text"),
    @JsonSubTypes.Type(value = MessagePart.Reasoning.class, name = "reasoning"),
    @JsonSubTypes.Type(value = MessagePart.Tool.class, name = "tool"),
    @JsonSubTypes.Type(value = MessagePart.SubagentReport.class, name = "subagent_report"),
    @JsonSubTypes.Type(value = MessagePart.CommandReport.class, name = "command_report"),
    @JsonSubTypes.Type(value = MessagePart.Patch.class, name = "patch"),
    @JsonSubTypes.Type(value = MessagePart.File.class, name = "file")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class MessagePart {

    private MessagePart() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code text} variant.
     *
     * @return whether it is
     */
    public final boolean isText() {
        return this instanceof Text;
    }

    /**
     * This value as the {@code text} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Text asText() {
        if (this instanceof Text) {
            return (Text) this;
        }
        throw new IllegalStateException("not the text variant: " + kind());
    }

    /**
     * Whether this is the {@code reasoning} variant.
     *
     * @return whether it is
     */
    public final boolean isReasoning() {
        return this instanceof Reasoning;
    }

    /**
     * This value as the {@code reasoning} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Reasoning asReasoning() {
        if (this instanceof Reasoning) {
            return (Reasoning) this;
        }
        throw new IllegalStateException("not the reasoning variant: " + kind());
    }

    /**
     * Whether this is the {@code tool} variant.
     *
     * @return whether it is
     */
    public final boolean isTool() {
        return this instanceof Tool;
    }

    /**
     * This value as the {@code tool} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Tool asTool() {
        if (this instanceof Tool) {
            return (Tool) this;
        }
        throw new IllegalStateException("not the tool variant: " + kind());
    }

    /**
     * Whether this is the {@code subagent_report} variant.
     *
     * @return whether it is
     */
    public final boolean isSubagentReport() {
        return this instanceof SubagentReport;
    }

    /**
     * This value as the {@code subagent_report} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SubagentReport asSubagentReport() {
        if (this instanceof SubagentReport) {
            return (SubagentReport) this;
        }
        throw new IllegalStateException("not the subagent_report variant: " + kind());
    }

    /**
     * Whether this is the {@code command_report} variant.
     *
     * @return whether it is
     */
    public final boolean isCommandReport() {
        return this instanceof CommandReport;
    }

    /**
     * This value as the {@code command_report} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CommandReport asCommandReport() {
        if (this instanceof CommandReport) {
            return (CommandReport) this;
        }
        throw new IllegalStateException("not the command_report variant: " + kind());
    }

    /**
     * Whether this is the {@code patch} variant.
     *
     * @return whether it is
     */
    public final boolean isPatch() {
        return this instanceof Patch;
    }

    /**
     * This value as the {@code patch} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Patch asPatch() {
        if (this instanceof Patch) {
            return (Patch) this;
        }
        throw new IllegalStateException("not the patch variant: " + kind());
    }

    /**
     * Whether this is the {@code file} variant.
     *
     * @return whether it is
     */
    public final boolean isFile() {
        return this instanceof File;
    }

    /**
     * This value as the {@code file} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final File asFile() {
        if (this instanceof File) {
            return (File) this;
        }
        throw new IllegalStateException("not the file variant: " + kind());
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
         * Visits the {@code text} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitText(MessagePartTextVariant value);

        /**
         * Visits the {@code reasoning} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitReasoning(MessagePartReasoningVariant value);

        /**
         * Visits the {@code tool} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitTool(MessagePartToolVariant value);

        /**
         * Visits the {@code subagent_report} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSubagentReport(MessagePartSubagentReportVariant value);

        /**
         * Visits the {@code command_report} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCommandReport(MessagePartCommandReportVariant value);

        /**
         * Visits the {@code patch} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPatch(MessagePartPatchVariant value);

        /**
         * Visits the {@code file} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFile(MessagePartFileVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown MessagePart variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code MessagePart}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MessagePart fromJson(String json) {
        return Utils.parse(json, MessagePart.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code text} variant. */
    @JsonTypeName("text")
    public static final class Text extends MessagePart {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private MessagePartTextVariant data;

        private Text() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Text(MessagePartTextVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Text of(MessagePartTextVariant data) {
            return new Text(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "text";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MessagePartTextVariant data() {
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
            Text that = (Text) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Text{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitText(data);
        }
    }

    /** The {@code reasoning} variant. */
    @JsonTypeName("reasoning")
    public static final class Reasoning extends MessagePart {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private MessagePartReasoningVariant data;

        private Reasoning() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Reasoning(MessagePartReasoningVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Reasoning of(MessagePartReasoningVariant data) {
            return new Reasoning(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "reasoning";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MessagePartReasoningVariant data() {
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
            Reasoning that = (Reasoning) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Reasoning{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitReasoning(data);
        }
    }

    /** The {@code tool} variant. */
    @JsonTypeName("tool")
    public static final class Tool extends MessagePart {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private MessagePartToolVariant data;

        private Tool() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Tool(MessagePartToolVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Tool of(MessagePartToolVariant data) {
            return new Tool(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "tool";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MessagePartToolVariant data() {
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
            Tool that = (Tool) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Tool{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitTool(data);
        }
    }

    /** The {@code subagent_report} variant. */
    @JsonTypeName("subagent_report")
    public static final class SubagentReport extends MessagePart {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private MessagePartSubagentReportVariant data;

        private SubagentReport() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SubagentReport(MessagePartSubagentReportVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SubagentReport of(MessagePartSubagentReportVariant data) {
            return new SubagentReport(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "subagent_report";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MessagePartSubagentReportVariant data() {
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
            SubagentReport that = (SubagentReport) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SubagentReport{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSubagentReport(data);
        }
    }

    /** The {@code command_report} variant. */
    @JsonTypeName("command_report")
    public static final class CommandReport extends MessagePart {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private MessagePartCommandReportVariant data;

        private CommandReport() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CommandReport(MessagePartCommandReportVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CommandReport of(MessagePartCommandReportVariant data) {
            return new CommandReport(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "command_report";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MessagePartCommandReportVariant data() {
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
            CommandReport that = (CommandReport) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CommandReport{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCommandReport(data);
        }
    }

    /** The {@code patch} variant. */
    @JsonTypeName("patch")
    public static final class Patch extends MessagePart {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private MessagePartPatchVariant data;

        private Patch() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Patch(MessagePartPatchVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Patch of(MessagePartPatchVariant data) {
            return new Patch(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "patch";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MessagePartPatchVariant data() {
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
            Patch that = (Patch) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Patch{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPatch(data);
        }
    }

    /** The {@code file} variant. */
    @JsonTypeName("file")
    public static final class File extends MessagePart {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private MessagePartFileVariant data;

        private File() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public File(MessagePartFileVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static File of(MessagePartFileVariant data) {
            return new File(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "file";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MessagePartFileVariant data() {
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
            File that = (File) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "File{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFile(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends MessagePart {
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
