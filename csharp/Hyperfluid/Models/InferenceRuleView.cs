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
/// One inference routing rule of the organization.
/// </summary>
public sealed partial record InferenceRuleView
{
    /// <summary>The <c>default_value</c> property.</summary>
    [JsonPropertyName("default_value")]
    public required SecurityPolicyValue DefaultValue { get; init; }

    /// <summary>The <c>own_value</c> property.</summary>
    [JsonPropertyName("own_value")]
    public required SecurityPolicyValue OwnValue { get; init; }

    /// <summary>
    /// Set for every organization by the platform operator: the organization cannot change it.
    /// </summary>
    [JsonPropertyName("platform_scoped")]
    public required bool PlatformScoped { get; init; }

    /// <summary>The <c>policy</c> property.</summary>
    [JsonPropertyName("policy")]
    public required SecurityPolicy Policy { get; init; }

    /// <summary>
    /// Rules that must be on for this one to apply.
    /// </summary>
    [JsonPropertyName("requires")]
    public required IReadOnlyList<SecurityPolicy> Requires { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required InferenceRuleSource Source { get; init; }

    /// <summary>
    /// When the organization's value was last set.
    /// </summary>
    [JsonPropertyName("updated_at")]
    public DateTimeOffset? UpdatedAt { get; init; }

    /// <summary>
    /// Who set the organization's value (an email, or a service account's client id).
    /// </summary>
    [JsonPropertyName("updated_by")]
    public string? UpdatedBy { get; init; }

    /// <summary>The <c>value</c> property.</summary>
    [JsonPropertyName("value")]
    public required SecurityPolicyValue Value { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InferenceRuleView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DefaultValue, other.DefaultValue)
        && global::Hyperfluid.Equality.Equal(OwnValue, other.OwnValue)
        && global::Hyperfluid.Equality.Equal(PlatformScoped, other.PlatformScoped)
        && global::Hyperfluid.Equality.Equal(Policy, other.Policy)
        && global::Hyperfluid.Equality.Equal(Requires, other.Requires)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(UpdatedBy, other.UpdatedBy)
        && global::Hyperfluid.Equality.Equal(Value, other.Value)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultValue));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnValue));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformScoped));
        hash.Add(global::Hyperfluid.Equality.Hash(Policy));
        hash.Add(global::Hyperfluid.Equality.Hash(Requires));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Value));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
