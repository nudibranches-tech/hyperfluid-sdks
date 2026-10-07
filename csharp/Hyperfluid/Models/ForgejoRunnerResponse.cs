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
/// Response DTO for a <c>ForgejoRunner</c> CR, including live status fields for
/// polling in the UI.
/// </summary>
public sealed partial record ForgejoRunnerResponse
{
    /// <summary>
    /// Names of the egress allow-lists attached to this runner.
    /// </summary>
    [JsonPropertyName("allowlists")]
    public required IReadOnlyList<string> Allowlists { get; init; }

    /// <summary>
    /// Extra egress FQDNs as stored on the CR, including the platform registry
    /// host the console injects at creation.
    /// </summary>
    [JsonPropertyName("extra_egress_fqdns")]
    public required IReadOnlyList<string> ExtraEgressFqdns { get; init; }

    /// <summary>The <c>flavor</c> property.</summary>
    [JsonPropertyName("flavor")]
    public required RunnerFlavorDto Flavor { get; init; }

    /// <summary>
    /// <c>metadata.generation</c> of the CR; compare with
    /// <c>status.egress_observed_generation</c> to detect a pending network change.
    /// </summary>
    [JsonPropertyName("generation")]
    public long? Generation { get; init; }

    /// <summary>
    /// Owning harbor UUID (from <c>spec.harbor_id</c>).
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>
    /// Runner registration labels (from <c>spec.labels</c>).
    /// </summary>
    [JsonPropertyName("labels")]
    public IReadOnlyList<string>? Labels { get; init; }

    /// <summary>
    /// CR <c>metadata.name</c>.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Owning organization UUID (from <c>spec.organization_id</c>).
    /// </summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// Platform OCI registry host CI jobs push to (from <c>spec.registry_host</c>).
    /// </summary>
    [JsonPropertyName("registry_host")]
    public string? RegistryHost { get; init; }

    /// <summary>
    /// Configured replica count (from <c>spec.replicas</c>).
    /// </summary>
    [JsonPropertyName("replicas")]
    public required int Replicas { get; init; }

    /// <summary>The <c>resources</c> property.</summary>
    [JsonPropertyName("resources")]
    public required RunnerResourcesDto Resources { get; init; }

    /// <summary>
    /// Runner container image (from <c>spec.runner_image</c>).
    /// </summary>
    [JsonPropertyName("runner_image")]
    public string? RunnerImage { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required ForgejoRunnerStatusResponse Status { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ForgejoRunnerResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allowlists, other.Allowlists)
        && global::Hyperfluid.Equality.Equal(ExtraEgressFqdns, other.ExtraEgressFqdns)
        && global::Hyperfluid.Equality.Equal(Flavor, other.Flavor)
        && global::Hyperfluid.Equality.Equal(Generation, other.Generation)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Labels, other.Labels)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(RegistryHost, other.RegistryHost)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(RunnerImage, other.RunnerImage)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allowlists));
        hash.Add(global::Hyperfluid.Equality.Hash(ExtraEgressFqdns));
        hash.Add(global::Hyperfluid.Equality.Hash(Flavor));
        hash.Add(global::Hyperfluid.Equality.Hash(Generation));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Labels));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(RegistryHost));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerImage));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
