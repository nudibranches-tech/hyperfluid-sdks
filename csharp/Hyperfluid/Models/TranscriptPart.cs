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
/// One piece of what the Builder did, in order.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(TranscriptPartConverter))]
public abstract partial record TranscriptPart
{
    private TranscriptPart() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>message</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Message(TranscriptPartMessageVariant Value) : TranscriptPart
    {
        /// <inheritdoc/>
        public override string Kind => "message";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Message"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator TranscriptPart(TranscriptPartMessageVariant value) => new Message(value);

    /// <summary>The <c>command</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Command(TranscriptPartCommandVariant Value) : TranscriptPart
    {
        /// <inheritdoc/>
        public override string Kind => "command";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Command"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator TranscriptPart(TranscriptPartCommandVariant value) => new Command(value);

    /// <summary>The <c>edit</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Edit(TranscriptPartEditVariant Value) : TranscriptPart
    {
        /// <inheritdoc/>
        public override string Kind => "edit";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Edit"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator TranscriptPart(TranscriptPartEditVariant value) => new Edit(value);

    /// <summary>The <c>omitted</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Omitted(TranscriptPartOmittedVariant Value) : TranscriptPart
    {
        /// <inheritdoc/>
        public override string Kind => "omitted";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Omitted"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator TranscriptPart(TranscriptPartOmittedVariant value) => new Omitted(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : TranscriptPart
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

internal sealed class TranscriptPartConverter : JsonConverter<TranscriptPart>
{
    public override TranscriptPart Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "message" => new TranscriptPart.Message(Json.Deserialize<TranscriptPartMessageVariant>(root, options)),
            "command" => new TranscriptPart.Command(Json.Deserialize<TranscriptPartCommandVariant>(root, options)),
            "edit" => new TranscriptPart.Edit(Json.Deserialize<TranscriptPartEditVariant>(root, options)),
            "omitted" => new TranscriptPart.Omitted(Json.Deserialize<TranscriptPartOmittedVariant>(root, options)),
            var tag => new TranscriptPart.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, TranscriptPart value, JsonSerializerOptions options)
    {
        if (value is TranscriptPart.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case TranscriptPart.Message variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case TranscriptPart.Command variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case TranscriptPart.Edit variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case TranscriptPart.Omitted variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
