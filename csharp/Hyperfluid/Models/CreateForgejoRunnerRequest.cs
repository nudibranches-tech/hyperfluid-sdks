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
/// Request body for creating a <c>ForgejoRunner</c> CR.
/// </summary>
/// <remarks>
/// The forge coordinates (namespace, container-app label) are resolved
/// automatically from <c>harbor_id</c> via <c>resolve_forge</c>; the caller never
/// supplies them directly.
/// </remarks>
public sealed partial record CreateForgejoRunnerRequest
{
    /// <summary>
    /// Names of this harbor's egress allow-lists (the same lists Dev
    /// Workstations attach) whose FQDNs the runner may also reach.
    /// </summary>
    [JsonPropertyName("allowlists")]
    public IReadOnlyList<string>? Allowlists { get; init; }

    /// <summary>
    /// Extra FQDNs the runner's <c>CiliumNetworkPolicy</c> allows egress to,
    /// beyond the mandatory set (in-cluster forge + console token endpoint).
    /// Hostnames only (HTTPS/443), validated like a workstation's extra FQDNs.
    /// </summary>
    [JsonPropertyName("extra_egress_fqdns")]
    public IReadOnlyList<string>? ExtraEgressFqdns { get; init; }

    /// <summary>The <c>flavor</c> property.</summary>
    [JsonPropertyName("flavor")]
    public RunnerFlavorDto? Flavor { get; init; }

    /// <summary>
    /// Forgejo runner labels assigned during registration
    /// (e.g. <c>["ubuntu-latest", "docker"]</c>).  Determines which <c>runs-on:</c>
    /// tags the runner accepts.
    /// </summary>
    [JsonPropertyName("labels")]
    public IReadOnlyList<string>? Labels { get; init; }

    /// <summary>
    /// CR name — must be a valid DNS-1123 label:
    /// lowercase alphanumeric characters and hyphens only, 1–63 chars,
    /// cannot start or end with a hyphen.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Number of runner pod replicas. Defaults to 1.
    /// </summary>
    [JsonPropertyName("replicas")]
    public int? Replicas { get; init; }

    /// <summary>
    /// Runner container image. Defaults to the pinned Forgejo runner release
    /// (<c>DEFAULT_RUNNER_IMAGE</c>). Override to pin a different tag or use a
    /// custom image compatible with the Forgejo runner binary CLI.
    /// </summary>
    [JsonPropertyName("runner_image")]
    public string? RunnerImage { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateForgejoRunnerRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allowlists, other.Allowlists)
        && global::Hyperfluid.Equality.Equal(ExtraEgressFqdns, other.ExtraEgressFqdns)
        && global::Hyperfluid.Equality.Equal(Flavor, other.Flavor)
        && global::Hyperfluid.Equality.Equal(Labels, other.Labels)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(RunnerImage, other.RunnerImage)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allowlists));
        hash.Add(global::Hyperfluid.Equality.Hash(ExtraEgressFqdns));
        hash.Add(global::Hyperfluid.Equality.Hash(Flavor));
        hash.Add(global::Hyperfluid.Equality.Hash(Labels));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerImage));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
