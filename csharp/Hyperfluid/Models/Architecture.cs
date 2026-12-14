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
/// What <c>GET …/products/{id}/architecture</c> answers.
/// </summary>
public sealed partial record Architecture
{
    /// <summary>The <c>before</c> property.</summary>
    [JsonPropertyName("before")]
    public ArchitectureFacts? Before { get; init; }

    /// <summary>The <c>change</c> property.</summary>
    [JsonPropertyName("change")]
    public ChangeRef? Change { get; init; }

    /// <summary>The <c>deployments</c> property.</summary>
    [JsonPropertyName("deployments")]
    public required IReadOnlyList<ArchDeployment> Deployments { get; init; }

    /// <summary>The <c>facts</c> property.</summary>
    [JsonPropertyName("facts")]
    public required ArchitectureFacts Facts { get; init; }

    /// <summary>
    /// The Guardrails of the Plan of the Change that made this version, or of the Change asked.
    /// </summary>
    [JsonPropertyName("guardrails")]
    public required IReadOnlyList<InvariantResult> Guardrails { get; init; }

    /// <summary>The <c>guardrails_from</c> property.</summary>
    [JsonPropertyName("guardrails_from")]
    public ChangeRef? GuardrailsFrom { get; init; }

    /// <summary>
    /// The Spec version read; absent for a Change.
    /// </summary>
    [JsonPropertyName("version")]
    public int? Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Architecture? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Before, other.Before)
        && global::Hyperfluid.Equality.Equal(Change, other.Change)
        && global::Hyperfluid.Equality.Equal(Deployments, other.Deployments)
        && global::Hyperfluid.Equality.Equal(Facts, other.Facts)
        && global::Hyperfluid.Equality.Equal(Guardrails, other.Guardrails)
        && global::Hyperfluid.Equality.Equal(GuardrailsFrom, other.GuardrailsFrom)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Before));
        hash.Add(global::Hyperfluid.Equality.Hash(Change));
        hash.Add(global::Hyperfluid.Equality.Hash(Deployments));
        hash.Add(global::Hyperfluid.Equality.Hash(Facts));
        hash.Add(global::Hyperfluid.Equality.Hash(Guardrails));
        hash.Add(global::Hyperfluid.Equality.Hash(GuardrailsFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
