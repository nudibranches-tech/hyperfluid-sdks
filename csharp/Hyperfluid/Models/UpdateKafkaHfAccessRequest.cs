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
/// A field absent keeps its value.
/// </summary>
public sealed partial record UpdateKafkaHfAccessRequest
{
    /// <summary>The <c>full_access</c> property.</summary>
    [JsonPropertyName("full_access")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> FullAccess { get; init; }

    /// <summary>The <c>grants</c> property.</summary>
    [JsonPropertyName("grants")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<KafkaGrantDto>?>))]
    public MaybeUnset<IReadOnlyList<KafkaGrantDto>?> Grants { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateKafkaHfAccessRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FullAccess, other.FullAccess)
        && global::Hyperfluid.Equality.Equal(Grants, other.Grants)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FullAccess));
        hash.Add(global::Hyperfluid.Equality.Hash(Grants));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
