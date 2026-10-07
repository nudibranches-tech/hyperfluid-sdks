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
/// Replace this key's tenant-set rate ceilings. Sent whole, never merged: an
/// absent (or null) axis CLEARS that ceiling, because clearing one is exactly
/// the operation an admin performs to loosen a limit and a merge patch would
/// read it as "leave it alone" (the same rule ADR-0039 applies to policies).
/// </summary>
public sealed partial record SetApiKeyRateLimitsRequest
{
    /// <summary>The <c>max_llm_rpm</c> property.</summary>
    [JsonPropertyName("max_llm_rpm")]
    public int? MaxLlmRpm { get; init; }

    /// <summary>The <c>max_llm_tpm</c> property.</summary>
    [JsonPropertyName("max_llm_tpm")]
    public long? MaxLlmTpm { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SetApiKeyRateLimitsRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(MaxLlmRpm, other.MaxLlmRpm)
        && global::Hyperfluid.Equality.Equal(MaxLlmTpm, other.MaxLlmTpm)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmRpm));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmTpm));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
