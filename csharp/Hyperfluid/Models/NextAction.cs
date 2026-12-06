// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(NextActionConverter))]
public abstract partial record NextAction
{
    private NextAction() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>widen_window</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record WidenWindow(NextActionWidenWindowVariant Value) : NextAction
    {
        /// <inheritdoc/>
        public override string Kind => "widen_window";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="WidenWindow"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator NextAction(NextActionWidenWindowVariant value) => new WidenWindow(value);

    /// <summary>The <c>keep_digging</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record KeepDigging(NextActionKeepDiggingVariant Value) : NextAction
    {
        /// <inheritdoc/>
        public override string Kind => "keep_digging";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="KeepDigging"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator NextAction(NextActionKeepDiggingVariant value) => new KeepDigging(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : NextAction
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

internal sealed class NextActionConverter : JsonConverter<NextAction>
{
    public override NextAction Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "widen_window" => new NextAction.WidenWindow(Json.Deserialize<NextActionWidenWindowVariant>(root, options)),
            "keep_digging" => new NextAction.KeepDigging(Json.Deserialize<NextActionKeepDiggingVariant>(root, options)),
            var tag => new NextAction.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, NextAction value, JsonSerializerOptions options)
    {
        if (value is NextAction.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case NextAction.WidenWindow variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case NextAction.KeepDigging variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
