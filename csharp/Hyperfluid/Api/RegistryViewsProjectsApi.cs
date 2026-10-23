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

/// <summary>The <c>registry_views.projects</c> operations, as <see cref="IRegistryViewsApi.Projects"/> exposes them; mock it in tests.</summary>
public interface IRegistryViewsProjectsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IRegistryViewsProjectsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>images</c> operations.</summary>
    IRegistryViewsProjectsImagesApi Images { get; }
}

/// <summary>The <c>registry_views.projects</c> operations, returning the status and headers of the response with its body.</summary>
public interface IRegistryViewsProjectsApiWithRawResponse
{
    /// <summary>The <c>images</c> operations, returning the status and headers of the response with its body.</summary>
    IRegistryViewsProjectsImagesApiWithRawResponse Images { get; }
}

/// <summary>The <c>registry_views.projects</c> operations. Get it from <see cref="RegistryViewsApi.Projects"/>.</summary>
public sealed partial class RegistryViewsProjectsApi : IRegistryViewsProjectsApi
{
    internal RegistryViewsProjectsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Images = new(transport);
    }

    /// <inheritdoc cref="IRegistryViewsProjectsApi.WithRawResponse"/>
    public RegistryViewsProjectsApiWithRawResponse WithRawResponse { get; }

    IRegistryViewsProjectsApiWithRawResponse IRegistryViewsProjectsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IRegistryViewsProjectsApi.Images"/>
    public RegistryViewsProjectsImagesApi Images { get; }

    IRegistryViewsProjectsImagesApi IRegistryViewsProjectsApi.Images => Images;
}

/// <summary>The <c>registry_views.projects</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class RegistryViewsProjectsApiWithRawResponse : IRegistryViewsProjectsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal RegistryViewsProjectsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Images = new(transport);
    }

    /// <inheritdoc cref="IRegistryViewsProjectsApiWithRawResponse.Images"/>
    public RegistryViewsProjectsImagesApiWithRawResponse Images { get; }

    IRegistryViewsProjectsImagesApiWithRawResponse IRegistryViewsProjectsApiWithRawResponse.Images => Images;
}
