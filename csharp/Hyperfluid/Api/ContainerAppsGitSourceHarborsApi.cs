// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>container_apps_git_source.harbors</c> operations, as <see cref="IContainerAppsGitSourceApi.Harbors"/> exposes them; mock it in tests.</summary>
public interface IContainerAppsGitSourceHarborsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IContainerAppsGitSourceHarborsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>container_apps</c> operations.</summary>
    IContainerAppsGitSourceHarborsContainerAppsApi ContainerApps { get; }
}

/// <summary>The <c>container_apps_git_source.harbors</c> operations, returning the status and headers of the response with its body.</summary>
public interface IContainerAppsGitSourceHarborsApiWithRawResponse
{
    /// <summary>The <c>container_apps</c> operations, returning the status and headers of the response with its body.</summary>
    IContainerAppsGitSourceHarborsContainerAppsApiWithRawResponse ContainerApps { get; }
}

/// <summary>The <c>container_apps_git_source.harbors</c> operations. Get it from <see cref="ContainerAppsGitSourceApi.Harbors"/>.</summary>
public sealed partial class ContainerAppsGitSourceHarborsApi : IContainerAppsGitSourceHarborsApi
{
    internal ContainerAppsGitSourceHarborsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        ContainerApps = new(transport);
    }

    /// <inheritdoc cref="IContainerAppsGitSourceHarborsApi.WithRawResponse"/>
    public ContainerAppsGitSourceHarborsApiWithRawResponse WithRawResponse { get; }

    IContainerAppsGitSourceHarborsApiWithRawResponse IContainerAppsGitSourceHarborsApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc cref="IContainerAppsGitSourceHarborsApi.ContainerApps"/>
    public ContainerAppsGitSourceHarborsContainerAppsApi ContainerApps { get; }

    IContainerAppsGitSourceHarborsContainerAppsApi IContainerAppsGitSourceHarborsApi.ContainerApps => ContainerApps;
}

/// <summary>The <c>container_apps_git_source.harbors</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ContainerAppsGitSourceHarborsApiWithRawResponse : IContainerAppsGitSourceHarborsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ContainerAppsGitSourceHarborsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        ContainerApps = new(transport);
    }

    /// <inheritdoc cref="IContainerAppsGitSourceHarborsApiWithRawResponse.ContainerApps"/>
    public ContainerAppsGitSourceHarborsContainerAppsApiWithRawResponse ContainerApps { get; }

    IContainerAppsGitSourceHarborsContainerAppsApiWithRawResponse IContainerAppsGitSourceHarborsApiWithRawResponse.ContainerApps =>
        ContainerApps;
}
