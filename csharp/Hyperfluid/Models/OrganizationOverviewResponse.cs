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
/// Per-service resource overview for an organization's home page.
/// </summary>
/// <remarks>
/// One indexed <c>COUNT(*)</c> (plus the distinct harbor slugs) per service in a
/// single query, plus a K8s list for model servings (no DB table), so the home
/// page loads its deployed-services grid in one request. Each card links into a
/// harbor that actually holds the resource (see [<c>ResourceOverviewResponse</c>]).
/// </remarks>
public sealed partial record OrganizationOverviewResponse
{
    /// <summary>The <c>ai_agents</c> property.</summary>
    [JsonPropertyName("ai_agents")]
    public required ResourceOverviewResponse AiAgents { get; init; }

    /// <summary>The <c>app_instances</c> property.</summary>
    [JsonPropertyName("app_instances")]
    public required ResourceOverviewResponse AppInstances { get; init; }

    /// <summary>The <c>catalogs</c> property.</summary>
    [JsonPropertyName("catalogs")]
    public required ResourceOverviewResponse Catalogs { get; init; }

    /// <summary>The <c>container_apps</c> property.</summary>
    [JsonPropertyName("container_apps")]
    public required ResourceOverviewResponse ContainerApps { get; init; }

    /// <summary>The <c>dashboards</c> property.</summary>
    [JsonPropertyName("dashboards")]
    public required ResourceOverviewResponse Dashboards { get; init; }

    /// <summary>The <c>databases</c> property.</summary>
    [JsonPropertyName("databases")]
    public required ResourceOverviewResponse Databases { get; init; }

    /// <summary>The <c>dev_workstations</c> property.</summary>
    [JsonPropertyName("dev_workstations")]
    public required ResourceOverviewResponse DevWorkstations { get; init; }

    /// <summary>The <c>key_value_caches</c> property.</summary>
    [JsonPropertyName("key_value_caches")]
    public required ResourceOverviewResponse KeyValueCaches { get; init; }

    /// <summary>The <c>message_queues</c> property.</summary>
    [JsonPropertyName("message_queues")]
    public required ResourceOverviewResponse MessageQueues { get; init; }

    /// <summary>The <c>model_servings</c> property.</summary>
    [JsonPropertyName("model_servings")]
    public required ResourceOverviewResponse ModelServings { get; init; }

    /// <summary>The <c>nextflow</c> property.</summary>
    [JsonPropertyName("nextflow")]
    public required ResourceOverviewResponse Nextflow { get; init; }

    /// <summary>The <c>pipelines</c> property.</summary>
    [JsonPropertyName("pipelines")]
    public required ResourceOverviewResponse Pipelines { get; init; }

    /// <summary>The <c>rabbitmqs</c> property.</summary>
    [JsonPropertyName("rabbitmqs")]
    public required ResourceOverviewResponse Rabbitmqs { get; init; }

    /// <summary>The <c>registry_projects</c> property.</summary>
    [JsonPropertyName("registry_projects")]
    public required ResourceOverviewResponse RegistryProjects { get; init; }

    /// <summary>The <c>sql_clusters</c> property.</summary>
    [JsonPropertyName("sql_clusters")]
    public required ResourceOverviewResponse SqlClusters { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrganizationOverviewResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AiAgents, other.AiAgents)
        && global::Hyperfluid.Equality.Equal(AppInstances, other.AppInstances)
        && global::Hyperfluid.Equality.Equal(Catalogs, other.Catalogs)
        && global::Hyperfluid.Equality.Equal(ContainerApps, other.ContainerApps)
        && global::Hyperfluid.Equality.Equal(Dashboards, other.Dashboards)
        && global::Hyperfluid.Equality.Equal(Databases, other.Databases)
        && global::Hyperfluid.Equality.Equal(DevWorkstations, other.DevWorkstations)
        && global::Hyperfluid.Equality.Equal(KeyValueCaches, other.KeyValueCaches)
        && global::Hyperfluid.Equality.Equal(MessageQueues, other.MessageQueues)
        && global::Hyperfluid.Equality.Equal(ModelServings, other.ModelServings)
        && global::Hyperfluid.Equality.Equal(Nextflow, other.Nextflow)
        && global::Hyperfluid.Equality.Equal(Pipelines, other.Pipelines)
        && global::Hyperfluid.Equality.Equal(Rabbitmqs, other.Rabbitmqs)
        && global::Hyperfluid.Equality.Equal(RegistryProjects, other.RegistryProjects)
        && global::Hyperfluid.Equality.Equal(SqlClusters, other.SqlClusters)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AiAgents));
        hash.Add(global::Hyperfluid.Equality.Hash(AppInstances));
        hash.Add(global::Hyperfluid.Equality.Hash(Catalogs));
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerApps));
        hash.Add(global::Hyperfluid.Equality.Hash(Dashboards));
        hash.Add(global::Hyperfluid.Equality.Hash(Databases));
        hash.Add(global::Hyperfluid.Equality.Hash(DevWorkstations));
        hash.Add(global::Hyperfluid.Equality.Hash(KeyValueCaches));
        hash.Add(global::Hyperfluid.Equality.Hash(MessageQueues));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelServings));
        hash.Add(global::Hyperfluid.Equality.Hash(Nextflow));
        hash.Add(global::Hyperfluid.Equality.Hash(Pipelines));
        hash.Add(global::Hyperfluid.Equality.Hash(Rabbitmqs));
        hash.Add(global::Hyperfluid.Equality.Hash(RegistryProjects));
        hash.Add(global::Hyperfluid.Equality.Hash(SqlClusters));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
