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
/// One limit of an API key, and the value asked for.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(LlmKeyLimitConverter))]
public abstract partial record LlmKeyLimit
{
    private LlmKeyLimit() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>budget</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Budget(LlmKeyLimitBudgetVariant Value) : LlmKeyLimit
    {
        /// <inheritdoc/>
        public override string Type => "budget";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Budget"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator LlmKeyLimit(LlmKeyLimitBudgetVariant value) => new Budget(value);

    /// <summary>The <c>rate</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Rate(LlmKeyLimitRateVariant Value) : LlmKeyLimit
    {
        /// <inheritdoc/>
        public override string Type => "rate";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Rate"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator LlmKeyLimit(LlmKeyLimitRateVariant value) => new Rate(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : LlmKeyLimit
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

internal sealed class LlmKeyLimitConverter : JsonConverter<LlmKeyLimit>
{
    public override LlmKeyLimit Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "budget" => new LlmKeyLimit.Budget(Json.Deserialize<LlmKeyLimitBudgetVariant>(root, options)),
            "rate" => new LlmKeyLimit.Rate(Json.Deserialize<LlmKeyLimitRateVariant>(root, options)),
            var tag => new LlmKeyLimit.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, LlmKeyLimit value, JsonSerializerOptions options)
    {
        if (value is LlmKeyLimit.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case LlmKeyLimit.Budget variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case LlmKeyLimit.Rate variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
