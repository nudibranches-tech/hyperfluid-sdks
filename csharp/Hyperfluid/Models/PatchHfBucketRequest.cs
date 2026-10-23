// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchHFBucketRequest</c> object.</summary>
public sealed partial record PatchHfBucketRequest
{
    /// <summary>
    /// Toggle write freeze. Reads stay unaffected.
    /// </summary>
    [JsonPropertyName("freeze_writes")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> FreezeWrites { get; init; }

    /// <summary>
    /// New per-bucket quota in GB. <c>Some(0)</c> clears the quota (admins only).
    /// </summary>
    [JsonPropertyName("quota_gb")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> QuotaGb { get; init; }

    /// <summary>
    /// Raise or lower the data classification (ADR-0048 D3, decision 13).
    /// Raising to <c>High</c> is refused when the bucket's zone resolves to a
    /// backend whose perimeter is <c>Outside</c> the customer's certified
    /// perimeter.
    /// </summary>
    [JsonPropertyName("sensitivity")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Sensitivity { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchHfBucketRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FreezeWrites, other.FreezeWrites)
        && global::Hyperfluid.Equality.Equal(QuotaGb, other.QuotaGb)
        && global::Hyperfluid.Equality.Equal(Sensitivity, other.Sensitivity)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FreezeWrites));
        hash.Add(global::Hyperfluid.Equality.Hash(QuotaGb));
        hash.Add(global::Hyperfluid.Equality.Hash(Sensitivity));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
