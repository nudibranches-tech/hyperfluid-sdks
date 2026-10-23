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

/// <summary>The <c>container_apps_git_source.container_apps</c> operations, as <see cref="IContainerAppsGitSourceApi.ContainerApps"/> exposes them; mock it in tests.</summary>
public interface IContainerAppsGitSourceContainerAppsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IContainerAppsGitSourceContainerAppsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>image_source</c> operations.</summary>
    IContainerAppsGitSourceContainerAppsImageSourceApi ImageSource { get; }
}

/// <summary>The <c>container_apps_git_source.container_apps</c> operations, returning the status and headers of the response with its body.</summary>
public interface IContainerAppsGitSourceContainerAppsApiWithRawResponse
{
    /// <summary>The <c>image_source</c> operations, returning the status and headers of the response with its body.</summary>
    IContainerAppsGitSourceContainerAppsImageSourceApiWithRawResponse ImageSource { get; }
}

/// <summary>The <c>container_apps_git_source.container_apps</c> operations. Get it from <see cref="ContainerAppsGitSourceApi.ContainerApps"/>.</summary>
public sealed partial class ContainerAppsGitSourceContainerAppsApi : IContainerAppsGitSourceContainerAppsApi
{
    internal ContainerAppsGitSourceContainerAppsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        ImageSource = new(transport);
    }

    /// <inheritdoc cref="IContainerAppsGitSourceContainerAppsApi.WithRawResponse"/>
    public ContainerAppsGitSourceContainerAppsApiWithRawResponse WithRawResponse { get; }

    IContainerAppsGitSourceContainerAppsApiWithRawResponse IContainerAppsGitSourceContainerAppsApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc cref="IContainerAppsGitSourceContainerAppsApi.ImageSource"/>
    public ContainerAppsGitSourceContainerAppsImageSourceApi ImageSource { get; }

    IContainerAppsGitSourceContainerAppsImageSourceApi IContainerAppsGitSourceContainerAppsApi.ImageSource =>
        ImageSource;
}

/// <summary>The <c>container_apps_git_source.container_apps</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ContainerAppsGitSourceContainerAppsApiWithRawResponse
    : IContainerAppsGitSourceContainerAppsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ContainerAppsGitSourceContainerAppsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        ImageSource = new(transport);
    }

    /// <inheritdoc cref="IContainerAppsGitSourceContainerAppsApiWithRawResponse.ImageSource"/>
    public ContainerAppsGitSourceContainerAppsImageSourceApiWithRawResponse ImageSource { get; }

    IContainerAppsGitSourceContainerAppsImageSourceApiWithRawResponse IContainerAppsGitSourceContainerAppsApiWithRawResponse.ImageSource =>
        ImageSource;
}
