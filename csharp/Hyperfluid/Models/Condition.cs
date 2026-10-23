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
/// An optional predicate that gates whether a grant applies, evaluated at
/// decision time against the principal's attributes (ABAC) or the request
/// context derived from the call's payload.
/// </summary>
/// <remarks>
/// <para>
/// The tagged representation lets new context sources be added without
/// reshaping stored grants. Matching is membership-based: a key may carry
/// multiple values (a user holding <c>region::occitanie</c> and <c>region::paris</c>, or
/// a create request tagging several labels), and the condition holds when
/// <c>value</c> is among them.
/// </para>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(ConditionConverter))]
public abstract partial record Condition
{
    private Condition() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>principal_attribute_equals</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record PrincipalAttributeEquals(ConditionPrincipalAttributeEqualsVariant Value) : Condition
    {
        /// <inheritdoc/>
        public override string Kind => "principal_attribute_equals";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="PrincipalAttributeEquals"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator Condition(ConditionPrincipalAttributeEqualsVariant value) =>
        new PrincipalAttributeEquals(value);

    /// <summary>The <c>request_attribute_equals</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record RequestAttributeEquals(ConditionRequestAttributeEqualsVariant Value) : Condition
    {
        /// <inheritdoc/>
        public override string Kind => "request_attribute_equals";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="RequestAttributeEquals"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator Condition(ConditionRequestAttributeEqualsVariant value) =>
        new RequestAttributeEquals(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : Condition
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

internal sealed class ConditionConverter : JsonConverter<Condition>
{
    public override Condition Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "principal_attribute_equals" => new Condition.PrincipalAttributeEquals(
                Json.Deserialize<ConditionPrincipalAttributeEqualsVariant>(root, options)
            ),
            "request_attribute_equals" => new Condition.RequestAttributeEquals(
                Json.Deserialize<ConditionRequestAttributeEqualsVariant>(root, options)
            ),
            var tag => new Condition.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, Condition value, JsonSerializerOptions options)
    {
        if (value is Condition.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case Condition.PrincipalAttributeEquals variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case Condition.RequestAttributeEquals variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
