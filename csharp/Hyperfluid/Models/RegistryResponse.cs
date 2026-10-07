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
/// The <c>registries</c> row returned by both the internal (operator) and external
/// (UI) registry routes. Defined once here to avoid the <c>RegistryResponse</c> /
/// <c>RegistryCrdResponse</c> split that previously existed across the bridge and
/// external create handlers — both structs had identical fields and identical
/// <c>From&lt;domain::Registry&gt;</c> impls.
/// </summary>
/// <remarks>
/// <para>
/// <c>is_ready</c> and <c>external_endpoint</c> are operator-synced status fields
/// (persisted via the internal <c>update_registry_status</c> endpoint). External
/// read handlers (list, get) serve these from the DB — never from the K8s API
/// server (CLAUDE.md operator architecture rule).
/// </para>
/// <para>
/// Referenced in both <c>InternalRegistriesApi</c> and <c>ExternalRegistriesApi</c>
/// OpenAPI component schemas; utoipa deduplicates by schema name so the single
/// <c>RegistryResponse</c> definition is emitted once in each generated spec.
/// </para>
/// </remarks>
public sealed partial record RegistryResponse
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>
    /// The external registry host once the reconciler reconciles the
    /// Gateway/HTTPRoute — the per-org subdomain <c>&lt;org&gt;.rg.&lt;base-domain&gt;</c>
    /// (ADR-0014 §Scoping amendment). <c>None</c> until ready.
    /// </summary>
    [JsonPropertyName("external_endpoint")]
    public string? ExternalEndpoint { get; init; }

    /// <summary>
    /// Harbor that owns this registry (one-per-harbor, ADR-0014 §Scoping).
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// <c>true</c> once the Registry reconciler stamps <c>Ready=True</c>.
    /// </summary>
    [JsonPropertyName("is_ready")]
    public required bool IsReady { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>registry_base_domain</c> property.</summary>
    [JsonPropertyName("registry_base_domain")]
    public required string RegistryBaseDomain { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RegistryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(ExternalEndpoint, other.ExternalEndpoint)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IsReady, other.IsReady)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(RegistryBaseDomain, other.RegistryBaseDomain)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IsReady));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(RegistryBaseDomain));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
