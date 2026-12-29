// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One renderable piece of an agent turn. opencode emits a rich part stream
/// (prose, reasoning, tool calls, filesystem patches); we surface the agentic
/// ones so the UI can show what the agent DID — files read/edited, commands
/// run, diffs applied — not just its final prose. <c>kind</c> is the discriminator.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(MessagePartConverter))]
public abstract partial record MessagePart
{
    private MessagePart() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>text</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Text(MessagePartTextVariant Value) : MessagePart
    {
        /// <inheritdoc/>
        public override string Kind => "text";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Text"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator MessagePart(MessagePartTextVariant value) => new Text(value);

    /// <summary>The <c>reasoning</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Reasoning(MessagePartReasoningVariant Value) : MessagePart
    {
        /// <inheritdoc/>
        public override string Kind => "reasoning";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Reasoning"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator MessagePart(MessagePartReasoningVariant value) => new Reasoning(value);

    /// <summary>The <c>tool</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Tool(MessagePartToolVariant Value) : MessagePart
    {
        /// <inheritdoc/>
        public override string Kind => "tool";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Tool"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator MessagePart(MessagePartToolVariant value) => new Tool(value);

    /// <summary>The <c>subagent_report</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SubagentReport(MessagePartSubagentReportVariant Value) : MessagePart
    {
        /// <inheritdoc/>
        public override string Kind => "subagent_report";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SubagentReport"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator MessagePart(MessagePartSubagentReportVariant value) => new SubagentReport(value);

    /// <summary>The <c>command_report</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record CommandReport(MessagePartCommandReportVariant Value) : MessagePart
    {
        /// <inheritdoc/>
        public override string Kind => "command_report";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="CommandReport"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator MessagePart(MessagePartCommandReportVariant value) => new CommandReport(value);

    /// <summary>The <c>patch</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Patch(MessagePartPatchVariant Value) : MessagePart
    {
        /// <inheritdoc/>
        public override string Kind => "patch";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Patch"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator MessagePart(MessagePartPatchVariant value) => new Patch(value);

    /// <summary>The <c>file</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record File(MessagePartFileVariant Value) : MessagePart
    {
        /// <inheritdoc/>
        public override string Kind => "file";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="File"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator MessagePart(MessagePartFileVariant value) => new File(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : MessagePart
    {
        /// <inheritdoc/>
        public override string Kind => Tag;

        /// <inheritdoc/>
        public bool Equals(Unrecognized? other) =>
            other is not null
            && base.Equals(other)
            && Tag == other.Tag
            && global::Hyperfluid.Equality.Equal(Raw, other.Raw);

        /// <inheritdoc/>
        public override int GetHashCode() => HashCode.Combine(base.GetHashCode(), Tag);
    }
}

internal sealed class MessagePartConverter : JsonConverter<MessagePart>
{
    public override MessagePart Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "text" => new MessagePart.Text(Json.Deserialize<MessagePartTextVariant>(root, options)),
            "reasoning" => new MessagePart.Reasoning(Json.Deserialize<MessagePartReasoningVariant>(root, options)),
            "tool" => new MessagePart.Tool(Json.Deserialize<MessagePartToolVariant>(root, options)),
            "subagent_report" => new MessagePart.SubagentReport(
                Json.Deserialize<MessagePartSubagentReportVariant>(root, options)
            ),
            "command_report" => new MessagePart.CommandReport(
                Json.Deserialize<MessagePartCommandReportVariant>(root, options)
            ),
            "patch" => new MessagePart.Patch(Json.Deserialize<MessagePartPatchVariant>(root, options)),
            "file" => new MessagePart.File(Json.Deserialize<MessagePartFileVariant>(root, options)),
            var tag => new MessagePart.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, MessagePart value, JsonSerializerOptions options)
    {
        if (value is MessagePart.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case MessagePart.Text variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case MessagePart.Reasoning variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case MessagePart.Tool variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case MessagePart.SubagentReport variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case MessagePart.CommandReport variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case MessagePart.Patch variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case MessagePart.File variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
