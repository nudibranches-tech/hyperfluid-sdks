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

/// <summary>The <c>container_apps_git_source</c> operations, as <see cref="IHyperfluidClient.ContainerAppsGitSource"/> exposes them; mock it in tests.</summary>
public interface IContainerAppsGitSourceApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IContainerAppsGitSourceApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>container_apps</c> operations.</summary>
    IContainerAppsGitSourceContainerAppsApi ContainerApps { get; }

    /// <summary>The <c>harbors</c> operations.</summary>
    IContainerAppsGitSourceHarborsApi Harbors { get; }
}

/// <summary>The <c>container_apps_git_source</c> operations, returning the status and headers of the response with its body.</summary>
public interface IContainerAppsGitSourceApiWithRawResponse
{
    /// <summary>The <c>container_apps</c> operations, returning the status and headers of the response with its body.</summary>
    IContainerAppsGitSourceContainerAppsApiWithRawResponse ContainerApps { get; }

    /// <summary>The <c>harbors</c> operations, returning the status and headers of the response with its body.</summary>
    IContainerAppsGitSourceHarborsApiWithRawResponse Harbors { get; }
}

/// <summary>The <c>container_apps_git_source</c> operations. Get it from <see cref="HyperfluidClient.ContainerAppsGitSource"/>.</summary>
public sealed partial class ContainerAppsGitSourceApi : IContainerAppsGitSourceApi
{
    internal ContainerAppsGitSourceApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        ContainerApps = new(transport);
        Harbors = new(transport);
    }

    /// <inheritdoc cref="IContainerAppsGitSourceApi.WithRawResponse"/>
    public ContainerAppsGitSourceApiWithRawResponse WithRawResponse { get; }

    IContainerAppsGitSourceApiWithRawResponse IContainerAppsGitSourceApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IContainerAppsGitSourceApi.ContainerApps"/>
    public ContainerAppsGitSourceContainerAppsApi ContainerApps { get; }

    IContainerAppsGitSourceContainerAppsApi IContainerAppsGitSourceApi.ContainerApps => ContainerApps;

    /// <inheritdoc cref="IContainerAppsGitSourceApi.Harbors"/>
    public ContainerAppsGitSourceHarborsApi Harbors { get; }

    IContainerAppsGitSourceHarborsApi IContainerAppsGitSourceApi.Harbors => Harbors;
}

/// <summary>The <c>container_apps_git_source</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ContainerAppsGitSourceApiWithRawResponse : IContainerAppsGitSourceApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ContainerAppsGitSourceApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        ContainerApps = new(transport);
        Harbors = new(transport);
    }

    /// <inheritdoc cref="IContainerAppsGitSourceApiWithRawResponse.ContainerApps"/>
    public ContainerAppsGitSourceContainerAppsApiWithRawResponse ContainerApps { get; }

    IContainerAppsGitSourceContainerAppsApiWithRawResponse IContainerAppsGitSourceApiWithRawResponse.ContainerApps =>
        ContainerApps;

    /// <inheritdoc cref="IContainerAppsGitSourceApiWithRawResponse.Harbors"/>
    public ContainerAppsGitSourceHarborsApiWithRawResponse Harbors { get; }

    IContainerAppsGitSourceHarborsApiWithRawResponse IContainerAppsGitSourceApiWithRawResponse.Harbors => Harbors;
}
