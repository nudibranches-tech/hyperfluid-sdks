// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DevWorkstationStatusResponse</c> object.</summary>
public sealed partial record DevWorkstationStatusResponse
{
    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>The <c>pod_name</c> property.</summary>
    [JsonPropertyName("pod_name")]
    public string? PodName { get; init; }

    /// <summary>The <c>pod_namespace</c> property.</summary>
    [JsonPropertyName("pod_namespace")]
    public string? PodNamespace { get; init; }

    /// <summary>
    /// <c>WorkstationTemplate</c> name the workstation was created from. <c>None</c> =
    /// platform default base.
    /// </summary>
    [JsonPropertyName("template_ref")]
    public string? TemplateRef { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DevWorkstationStatusResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(PodName, other.PodName)
        && global::Hyperfluid.Equality.Equal(PodNamespace, other.PodNamespace)
        && global::Hyperfluid.Equality.Equal(TemplateRef, other.TemplateRef)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(PodName));
        hash.Add(global::Hyperfluid.Equality.Hash(PodNamespace));
        hash.Add(global::Hyperfluid.Equality.Hash(TemplateRef));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
