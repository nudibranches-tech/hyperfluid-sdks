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
/// What a version touches that a rule may ask about. Named <c>YggRuleCondition</c> in the API: another
/// schema of the console is called <c>Condition</c>.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(YggRuleConditionConverter))]
public abstract partial record YggRuleCondition
{
    private YggRuleCondition() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>external</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record External(YggRuleConditionExternalVariant Value) : YggRuleCondition
    {
        /// <inheritdoc/>
        public override string Type => "external";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="External"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator YggRuleCondition(YggRuleConditionExternalVariant value) => new External(value);

    /// <summary>The <c>uses_model</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record UsesModel(YggRuleConditionUsesModelVariant Value) : YggRuleCondition
    {
        /// <inheritdoc/>
        public override string Type => "uses_model";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="UsesModel"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator YggRuleCondition(YggRuleConditionUsesModelVariant value) => new UsesModel(value);

    /// <summary>The <c>adds_resource</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record AddsResource(YggRuleConditionAddsResourceVariant Value) : YggRuleCondition
    {
        /// <inheritdoc/>
        public override string Type => "adds_resource";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="AddsResource"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator YggRuleCondition(YggRuleConditionAddsResourceVariant value) =>
        new AddsResource(value);

    /// <summary>The <c>over_budget</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record OverBudget(YggRuleConditionOverBudgetVariant Value) : YggRuleCondition
    {
        /// <inheritdoc/>
        public override string Type => "over_budget";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="OverBudget"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator YggRuleCondition(YggRuleConditionOverBudgetVariant value) => new OverBudget(value);

    /// <summary>The <c>always</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Always(YggRuleConditionAlwaysVariant Value) : YggRuleCondition
    {
        /// <inheritdoc/>
        public override string Type => "always";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Always"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator YggRuleCondition(YggRuleConditionAlwaysVariant value) => new Always(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : YggRuleCondition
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

internal sealed class YggRuleConditionConverter : JsonConverter<YggRuleCondition>
{
    public override YggRuleCondition Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "external" => new YggRuleCondition.External(
                Json.Deserialize<YggRuleConditionExternalVariant>(root, options)
            ),
            "uses_model" => new YggRuleCondition.UsesModel(
                Json.Deserialize<YggRuleConditionUsesModelVariant>(root, options)
            ),
            "adds_resource" => new YggRuleCondition.AddsResource(
                Json.Deserialize<YggRuleConditionAddsResourceVariant>(root, options)
            ),
            "over_budget" => new YggRuleCondition.OverBudget(
                Json.Deserialize<YggRuleConditionOverBudgetVariant>(root, options)
            ),
            "always" => new YggRuleCondition.Always(Json.Deserialize<YggRuleConditionAlwaysVariant>(root, options)),
            var tag => new YggRuleCondition.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, YggRuleCondition value, JsonSerializerOptions options)
    {
        if (value is YggRuleCondition.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case YggRuleCondition.External variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case YggRuleCondition.UsesModel variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case YggRuleCondition.AddsResource variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case YggRuleCondition.OverBudget variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case YggRuleCondition.Always variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
