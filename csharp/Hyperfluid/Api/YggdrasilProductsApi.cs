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

/// <summary>The <c>yggdrasil.products</c> operations, as <see cref="IYggdrasilApi.Products"/> exposes them; mock it in tests.</summary>
public interface IYggdrasilProductsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilProductsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>code</c> operations.</summary>
    IYggdrasilProductsCodeApi Code { get; }

    /// <summary>The <c>design</c> operations.</summary>
    IYggdrasilProductsDesignApi Design { get; }

    /// <summary>The <c>environments</c> operations.</summary>
    IYggdrasilProductsEnvironmentsApi Environments { get; }

    /// <summary>The <c>releases</c> operations.</summary>
    IYggdrasilProductsReleasesApi Releases { get; }

    /// <summary>The <c>style</c> operations.</summary>
    IYggdrasilProductsStyleApi Style { get; }

    /// <summary>
    /// A product with its owner, Changes and releases.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ProductView> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Delete a product and its history; refused while an environment has an app or a Change is open.
    /// Its repository is archived, never deleted.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Rename a product, change its owner or steward team (the current team must
    /// consent and be a member, a holder of <c>GroupUpdate</c> repairs a lost one), or
    /// name its Preview and Production harbor, which must be the catalog's own.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="updateProductRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ProductView> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        UpdateProductRequest updateProductRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// What the product is made of and where it runs: its parts, databases, volumes and links, each with
    /// the file and line it is read from, at a recorded version of <c>main</c> (the head by default) or for
    /// a Change (before and after); the deployments that run it now; and the Guardrails of the Plan
    /// that made it.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<Architecture> RetrieveArchitectureAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsRetrieveArchitectureOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The hosts the product's architect allowed for its Builder sessions (on top of the forge, the
    /// model and the hosts its template declares), whether the caller may allow one, and the team that
    /// decides: the steward team, else the owner team.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BuilderEgressView> RetrieveBuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Replace the hosts allowed for the product's Builder sessions: a host taken away leaves the
    /// profile when the next run starts, one added reaches it at once. Only the steward team, else the
    /// owner team, may.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="setBuilderEgressRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BuilderEgressView> UpdateBuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SetBuilderEgressRequest setBuilderEgressRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Allow a host a Builder ran into for every Builder session of the product: kept with the
    /// product (every teammate's run gets it too) and added at once to the product's Builder profile,
    /// so a run blocked on it goes on without a restart. Only the steward team, else the owner team,
    /// may.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="allowBuilderEgressRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BuilderEgressView> BuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        AllowBuilderEgressRequest allowBuilderEgressRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Open a Change on a product: a branch of its repository, a proposal, and, for the Assistant, the
    /// Spec it wrote from a sentence, in one commit by the caller.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="createChangeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ChangeView> CreateChangeAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        CreateChangeRequest createChangeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Run the Example checks of the release Staging runs. The console calls the
    /// app over HTTP, step by step, and stores what it answers on Staging: only
    /// these results make an Example Checked or Failing. The owner or the technical
    /// team runs them, once a minute per product, while Staging runs the release
    /// and is Ready.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EnvironmentView> CreateCheckAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Describe what's built: opens a draft Change of kind <c>describe</c> ("Describe what's built", by the
    /// caller) with the proposals the files make (Parts, Entities, Decisions, Roles), asks a crawl of
    /// <c>main</c>'s Build, and starts the Assistant. While one is open, 409 <c>describe_in_progress: &lt;id&gt;</c>
    /// names it.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="describeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DescribeStarted> DescribeAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        DescribeRequest describeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Make another live Change the caller's current draft on this product.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="setDraftRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ProductView> UpdateDraftAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SetDraftRequest setDraftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Edit the Spec where it is read: Need, Rule, Example and Access items go into the caller's
    /// current draft (created by the first edit) as OpenSpec delta files committed as the caller; a
    /// Resource rewrites the draft's <c>yggdrasil/resources.yaml</c> (its <c>infra</c> layer), admitted against
    /// the resource kind registry and what the organization offers.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="specEditRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SpecEditResult> CreateEditAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SpecEditRequest specEditRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// What happened to a product, newest first: every step of its Changes, and each release's life
    /// (cut, built, put on Staging, checked, signed off, put live, returned), each row naming who,
    /// when, and the Change, release and environment it is about.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ProductActivity> ListEventsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Open the product in the forge: the caller, a person of the product's owner or steward team, is
    /// put in the repository's forge write team (Change branches and comments; <c>main</c> and the tags stay
    /// the console's), and gets the page to open: the repository, or the request to merge of the
    /// Change <c>change_id</c> (its branch while it has none). Nobody else's access changes.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="forgeAccessRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ForgeAccess> ForgeAccessAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        ForgeAccessRequest forgeAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The later versions a product keeps beside it since it was built from its first one ("Choose a
    /// first version"), by number: what the app's page offers to build next. A read.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<NextVersion>> ListNextVersionsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The product's <c>openspec/</c> folder at a recorded Spec version, archive included, as a zip.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>The response once its headers arrive, its body streaming in: dispose of it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BinaryResponse> ExportOpenspecAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsExportOpenspecOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The people of a product: the members of its owner and technical teams, one row per person
    /// with every role they hold.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ProductPeople> RetrievePeopleAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The Previews of the product's draft and open Changes, the newest Change first: running, asleep
    /// (since when), stopped (by whom, when), and whether the caller may stop or start each. One
    /// query; nothing is asked of Kubernetes.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<PreviewEntry>> ListPreviewsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The resource kinds a product's Spec may declare (PostgreSQL, bucket, secret, model), each with
    /// whether the organization offers it now, the feature it needs, what its <c>config</c> reads and what
    /// removing one does; the models the organization's AI gateway offers the product.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResourceKindsView> ListResourceKindsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The Spec at a recorded version of <c>main</c>, or at the head of an open Change's branch, read from the
    /// repository: its items, parts, Interfaces, edges, resources and files, and what is wrong in them.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SpecView> RetrieveSpecAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsRetrieveSpecOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.products</c> operations, returning the status and headers of the response with its body.</summary>
public interface IYggdrasilProductsApiWithRawResponse
{
    /// <summary>The <c>code</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilProductsCodeApiWithRawResponse Code { get; }

    /// <summary>The <c>design</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilProductsDesignApiWithRawResponse Design { get; }

    /// <summary>The <c>environments</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilProductsEnvironmentsApiWithRawResponse Environments { get; }

    /// <summary>The <c>releases</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilProductsReleasesApiWithRawResponse Releases { get; }

    /// <summary>The <c>style</c> operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilProductsStyleApiWithRawResponse Style { get; }

    /// <summary><see cref="IYggdrasilProductsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ProductView>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="updateProductRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ProductView>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        UpdateProductRequest updateProductRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.RetrieveArchitectureAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<Architecture>> RetrieveArchitectureAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsRetrieveArchitectureOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.RetrieveBuilderEgressAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BuilderEgressView>> RetrieveBuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.UpdateBuilderEgressAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="setBuilderEgressRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BuilderEgressView>> UpdateBuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SetBuilderEgressRequest setBuilderEgressRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.BuilderEgressAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="allowBuilderEgressRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BuilderEgressView>> BuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        AllowBuilderEgressRequest allowBuilderEgressRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.CreateChangeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="createChangeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ChangeView>> CreateChangeAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        CreateChangeRequest createChangeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.CreateCheckAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EnvironmentView>> CreateCheckAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.DescribeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="describeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DescribeStarted>> DescribeAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        DescribeRequest describeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.UpdateDraftAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="setDraftRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ProductView>> UpdateDraftAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SetDraftRequest setDraftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.CreateEditAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="specEditRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SpecEditResult>> CreateEditAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SpecEditRequest specEditRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.ListEventsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ProductActivity>> ListEventsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.ForgeAccessAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="forgeAccessRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ForgeAccess>> ForgeAccessAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        ForgeAccessRequest forgeAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.ListNextVersionsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<NextVersion>>> ListNextVersionsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.ExportOpenspecAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BinaryResponse>> ExportOpenspecAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsExportOpenspecOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.RetrievePeopleAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ProductPeople>> RetrievePeopleAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.ListPreviewsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<PreviewEntry>>> ListPreviewsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.ListResourceKindsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResourceKindsView>> ListResourceKindsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilProductsApi.RetrieveSpecAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="productId">The <c>product_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SpecView>> RetrieveSpecAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsRetrieveSpecOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.products</c> operations. Get it from <see cref="YggdrasilApi.Products"/>.</summary>
public sealed partial class YggdrasilProductsApi : IYggdrasilProductsApi
{
    internal YggdrasilProductsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Code = new(transport);
        Design = new(transport);
        Environments = new(transport);
        Releases = new(transport);
        Style = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilProductsApi.WithRawResponse"/>
    public YggdrasilProductsApiWithRawResponse WithRawResponse { get; }

    IYggdrasilProductsApiWithRawResponse IYggdrasilProductsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IYggdrasilProductsApi.Code"/>
    public YggdrasilProductsCodeApi Code { get; }

    IYggdrasilProductsCodeApi IYggdrasilProductsApi.Code => Code;

    /// <inheritdoc cref="IYggdrasilProductsApi.Design"/>
    public YggdrasilProductsDesignApi Design { get; }

    IYggdrasilProductsDesignApi IYggdrasilProductsApi.Design => Design;

    /// <inheritdoc cref="IYggdrasilProductsApi.Environments"/>
    public YggdrasilProductsEnvironmentsApi Environments { get; }

    IYggdrasilProductsEnvironmentsApi IYggdrasilProductsApi.Environments => Environments;

    /// <inheritdoc cref="IYggdrasilProductsApi.Releases"/>
    public YggdrasilProductsReleasesApi Releases { get; }

    IYggdrasilProductsReleasesApi IYggdrasilProductsApi.Releases => Releases;

    /// <inheritdoc cref="IYggdrasilProductsApi.Style"/>
    public YggdrasilProductsStyleApi Style { get; }

    IYggdrasilProductsStyleApi IYggdrasilProductsApi.Style => Style;

    /// <inheritdoc/>
    public async Task<ProductView> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, harborId, productId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, harborId, productId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<ProductView> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        UpdateProductRequest updateProductRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, harborId, productId, updateProductRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<Architecture> RetrieveArchitectureAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsRetrieveArchitectureOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveArchitectureAsync(organizationId, harborId, productId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<BuilderEgressView> RetrieveBuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveBuilderEgressAsync(organizationId, harborId, productId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<BuilderEgressView> UpdateBuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SetBuilderEgressRequest setBuilderEgressRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateBuilderEgressAsync(
                organizationId,
                harborId,
                productId,
                setBuilderEgressRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<BuilderEgressView> BuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        AllowBuilderEgressRequest allowBuilderEgressRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .BuilderEgressAsync(
                organizationId,
                harborId,
                productId,
                allowBuilderEgressRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ChangeView> CreateChangeAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        CreateChangeRequest createChangeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateChangeAsync(
                organizationId,
                harborId,
                productId,
                createChangeRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EnvironmentView> CreateCheckAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateCheckAsync(organizationId, harborId, productId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<DescribeStarted> DescribeAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        DescribeRequest describeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DescribeAsync(organizationId, harborId, productId, describeRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ProductView> UpdateDraftAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SetDraftRequest setDraftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDraftAsync(organizationId, harborId, productId, setDraftRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SpecEditResult> CreateEditAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SpecEditRequest specEditRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateEditAsync(organizationId, harborId, productId, specEditRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ProductActivity> ListEventsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListEventsAsync(organizationId, harborId, productId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ForgeAccess> ForgeAccessAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        ForgeAccessRequest forgeAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ForgeAccessAsync(
                organizationId,
                harborId,
                productId,
                forgeAccessRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<NextVersion>> ListNextVersionsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListNextVersionsAsync(organizationId, harborId, productId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<BinaryResponse> ExportOpenspecAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsExportOpenspecOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ExportOpenspecAsync(organizationId, harborId, productId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ProductPeople> RetrievePeopleAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrievePeopleAsync(organizationId, harborId, productId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<PreviewEntry>> ListPreviewsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListPreviewsAsync(organizationId, harborId, productId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ResourceKindsView> ListResourceKindsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListResourceKindsAsync(organizationId, harborId, productId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SpecView> RetrieveSpecAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsRetrieveSpecOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveSpecAsync(organizationId, harborId, productId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>yggdrasil.products</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class YggdrasilProductsApiWithRawResponse : IYggdrasilProductsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal YggdrasilProductsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Code = new(transport);
        Design = new(transport);
        Environments = new(transport);
        Releases = new(transport);
        Style = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilProductsApiWithRawResponse.Code"/>
    public YggdrasilProductsCodeApiWithRawResponse Code { get; }

    IYggdrasilProductsCodeApiWithRawResponse IYggdrasilProductsApiWithRawResponse.Code => Code;

    /// <inheritdoc cref="IYggdrasilProductsApiWithRawResponse.Design"/>
    public YggdrasilProductsDesignApiWithRawResponse Design { get; }

    IYggdrasilProductsDesignApiWithRawResponse IYggdrasilProductsApiWithRawResponse.Design => Design;

    /// <inheritdoc cref="IYggdrasilProductsApiWithRawResponse.Environments"/>
    public YggdrasilProductsEnvironmentsApiWithRawResponse Environments { get; }

    IYggdrasilProductsEnvironmentsApiWithRawResponse IYggdrasilProductsApiWithRawResponse.Environments => Environments;

    /// <inheritdoc cref="IYggdrasilProductsApiWithRawResponse.Releases"/>
    public YggdrasilProductsReleasesApiWithRawResponse Releases { get; }

    IYggdrasilProductsReleasesApiWithRawResponse IYggdrasilProductsApiWithRawResponse.Releases => Releases;

    /// <inheritdoc cref="IYggdrasilProductsApiWithRawResponse.Style"/>
    public YggdrasilProductsStyleApiWithRawResponse Style { get; }

    IYggdrasilProductsStyleApiWithRawResponse IYggdrasilProductsApiWithRawResponse.Style => Style;

    /// <inheritdoc/>
    public Task<ApiResponse<ProductView>> RetrieveAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}",
            "yggdrasil_products.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ProductView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}",
            "yggdrasil_products.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ProductView>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        UpdateProductRequest updateProductRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateProductRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}",
            "yggdrasil_products.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateProductRequest, HyperfluidJsonContext.Default.UpdateProductRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ProductView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<Architecture>> RetrieveArchitectureAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsRetrieveArchitectureOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/architecture",
            "yggdrasil_products.retrieve_architecture"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("version", options?.Version);
        request.AddQuery("change", options?.Change);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.Architecture,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BuilderEgressView>> RetrieveBuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/builder-egress",
            "yggdrasil_products.retrieve_builder_egress"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BuilderEgressView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BuilderEgressView>> UpdateBuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SetBuilderEgressRequest setBuilderEgressRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setBuilderEgressRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/builder-egress",
            "yggdrasil_products.update_builder_egress"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(setBuilderEgressRequest, HyperfluidJsonContext.Default.SetBuilderEgressRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BuilderEgressView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BuilderEgressView>> BuilderEgressAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        AllowBuilderEgressRequest allowBuilderEgressRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(allowBuilderEgressRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/builder-egress",
            "yggdrasil_products.builder_egress"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(allowBuilderEgressRequest, HyperfluidJsonContext.Default.AllowBuilderEgressRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BuilderEgressView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ChangeView>> CreateChangeAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        CreateChangeRequest createChangeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createChangeRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/changes",
            "yggdrasil_products.create_change"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createChangeRequest, HyperfluidJsonContext.Default.CreateChangeRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ChangeView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EnvironmentView>> CreateCheckAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/checks",
            "yggdrasil_products.create_check"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.EnvironmentView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DescribeStarted>> DescribeAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        DescribeRequest describeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(describeRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/describe",
            "yggdrasil_products.describe"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(describeRequest, HyperfluidJsonContext.Default.DescribeRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DescribeStarted,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ProductView>> UpdateDraftAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SetDraftRequest setDraftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setDraftRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/draft",
            "yggdrasil_products.update_draft"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(setDraftRequest, HyperfluidJsonContext.Default.SetDraftRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ProductView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SpecEditResult>> CreateEditAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        SpecEditRequest specEditRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(specEditRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/edits",
            "yggdrasil_products.create_edit"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(specEditRequest, HyperfluidJsonContext.Default.SpecEditRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SpecEditResult,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ProductActivity>> ListEventsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/events",
            "yggdrasil_products.list_events"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ProductActivity,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ForgeAccess>> ForgeAccessAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        ForgeAccessRequest forgeAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(forgeAccessRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/forge-access",
            "yggdrasil_products.forge_access"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(forgeAccessRequest, HyperfluidJsonContext.Default.ForgeAccessRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ForgeAccess,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<NextVersion>>> ListNextVersionsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/next-versions",
            "yggdrasil_products.list_next_versions"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListNextVersion,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BinaryResponse>> ExportOpenspecAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsExportOpenspecOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/openspec",
            "yggdrasil_products.export_openspec"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("version", options?.Version);
        return _transport.SendBinaryAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ProductPeople>> RetrievePeopleAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/people",
            "yggdrasil_products.retrieve_people"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ProductPeople,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<PreviewEntry>>> ListPreviewsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/previews",
            "yggdrasil_products.list_previews"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListPreviewEntry,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResourceKindsView>> ListResourceKindsAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/resource-kinds",
            "yggdrasil_products.list_resource_kinds"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResourceKindsView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SpecView>> RetrieveSpecAsync(
        Guid organizationId,
        Guid harborId,
        Guid productId,
        YggdrasilProductsRetrieveSpecOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var productIdSegment = ApiRequest.EncodePathParam(
            "product_id",
            productId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/products/{productIdSegment}/spec",
            "yggdrasil_products.retrieve_spec"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("version", options?.Version);
        request.AddQuery("change_id", options?.ChangeId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SpecView,
            requestOptions,
            cancellationToken
        );
    }
}
