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
/// Partial update of a workstation's egress network settings. Every field is
/// optional; only present fields are applied to the CR <c>spec.network</c>.
/// </summary>
public sealed partial record UpdateDevWorkstationNetworkRequest
{
    /// <summary>
    /// Replaces the workstation's referenced <c>EgressAllowlist</c> names when
    /// present. Each must exist in the workstation's harbor namespace.
    /// </summary>
    [JsonPropertyName("allowlists")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Allowlists { get; init; }

    /// <summary>
    /// Egress allow-list profile: <c>default</c> | <c>restricted</c> | <c>extended</c>.
    /// </summary>
    [JsonPropertyName("egress_profile")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> EgressProfile { get; init; }

    /// <summary>
    /// Replaces the workstation's extra FQDNs when present.
    /// </summary>
    [JsonPropertyName("extra_fqdns")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> ExtraFqdns { get; init; }

    /// <summary>
    /// Replaces the workstation's selected managed LLM providers when present.
    /// </summary>
    [JsonPropertyName("llm_providers")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> LlmProviders { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateDevWorkstationNetworkRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allowlists, other.Allowlists)
        && global::Hyperfluid.Equality.Equal(EgressProfile, other.EgressProfile)
        && global::Hyperfluid.Equality.Equal(ExtraFqdns, other.ExtraFqdns)
        && global::Hyperfluid.Equality.Equal(LlmProviders, other.LlmProviders)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allowlists));
        hash.Add(global::Hyperfluid.Equality.Hash(EgressProfile));
        hash.Add(global::Hyperfluid.Equality.Hash(ExtraFqdns));
        hash.Add(global::Hyperfluid.Equality.Hash(LlmProviders));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
