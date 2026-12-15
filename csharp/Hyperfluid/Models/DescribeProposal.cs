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
/// What keeping a proposal writes.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(DescribeProposalConverter))]
public abstract partial record DescribeProposal
{
    private DescribeProposal() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>item</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Item(DescribeProposalItemVariant Value) : DescribeProposal
    {
        /// <inheritdoc/>
        public override string Type => "item";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Item"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DescribeProposal(DescribeProposalItemVariant value) => new Item(value);

    /// <summary>The <c>part</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Part(DescribeProposalPartVariant Value) : DescribeProposal
    {
        /// <inheritdoc/>
        public override string Type => "part";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Part"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DescribeProposal(DescribeProposalPartVariant value) => new Part(value);

    /// <summary>The <c>interface</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Interface(DescribeProposalInterfaceVariant Value) : DescribeProposal
    {
        /// <inheritdoc/>
        public override string Type => "interface";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Interface"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator DescribeProposal(DescribeProposalInterfaceVariant value) => new Interface(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : DescribeProposal
    {
        /// <inheritdoc/>
        public override string Type => Tag;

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

internal sealed class DescribeProposalConverter : JsonConverter<DescribeProposal>
{
    public override DescribeProposal Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "item" => new DescribeProposal.Item(Json.Deserialize<DescribeProposalItemVariant>(root, options)),
            "part" => new DescribeProposal.Part(Json.Deserialize<DescribeProposalPartVariant>(root, options)),
            "interface" => new DescribeProposal.Interface(
                Json.Deserialize<DescribeProposalInterfaceVariant>(root, options)
            ),
            var tag => new DescribeProposal.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, DescribeProposal value, JsonSerializerOptions options)
    {
        if (value is DescribeProposal.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case DescribeProposal.Item variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DescribeProposal.Part variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case DescribeProposal.Interface variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
